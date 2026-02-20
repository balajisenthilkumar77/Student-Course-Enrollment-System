import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:mysql://localhost:3306/appdb";
        String user = "root";
        String pass = "vsb@123";   // change

        return DriverManager.getConnection(url,user,pass);
    }
}