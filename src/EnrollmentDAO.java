import java.sql.*;

public class EnrollmentDAO {

    public static void enroll(int studentId,int courseId) throws Exception{

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
        con.prepareStatement("insert into enrollments values(?,?)");

        ps.setInt(1,studentId);
        ps.setInt(2,courseId);

        ps.executeUpdate();
        con.close();

        System.out.println("Enrollment successful");
    }
}