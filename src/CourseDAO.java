

import java.sql.*;

public class CourseDAO {

    public static void insertCourse(Course c) throws Exception{

        if(c.getCredits()==0)
            throw new IllegalArgumentException("Credits required");

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
        con.prepareStatement("insert into courses values(?,?,?)");

        ps.setInt(1,c.getId());
        ps.setString(2,c.getName());
        ps.setInt(3,c.getCredits());

        ps.executeUpdate();
        con.close();

        System.out.println("Course added successfully");
    }
}
