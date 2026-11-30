package set1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/college_db";
        String user = "root";
        String password = "sneha";
        return DriverManager.getConnection(url, user, password);
    }
}
