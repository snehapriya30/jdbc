package set2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/company_db1";
        String user = "root";
        String password = "sneha955";
        return DriverManager.getConnection(url, user, password);
    }
}
