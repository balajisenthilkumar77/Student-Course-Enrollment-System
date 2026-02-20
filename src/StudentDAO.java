import java.sql.*;

public class StudentDAO {

    public static void insertStudent(Student s) throws Exception{

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
        con.prepareStatement("insert into students values(?,?,?,?)");

        ps.setInt(1,s.getId());
        ps.setString(2,s.getName());
        ps.setInt(3,s.getAge());
        ps.setString(4,s.getDepartment());

        ps.executeUpdate();
        con.close();

        System.out.println("Student added successfully");
    }

    public static void filterByDepartment(String dept) throws Exception{

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
        con.prepareStatement("select * from students where department=?");

        ps.setString(1,dept);

        ResultSet rs = ps.executeQuery();

        boolean found=false;

        while(rs.next()){
            found=true;
            System.out.println(
                    rs.getInt(1)+" "+
                    rs.getString(2)+" "+
                    rs.getString(4)
            );
        }

        if(!found)
            throw new DepartmentNotFoundException(
                    "Department "+dept+" has no students");

        con.close();
    }
}