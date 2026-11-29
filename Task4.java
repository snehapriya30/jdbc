import java.sql.*;
import java.util.Scanner;
public class Task4 {
    static void display(Connection con, String sql, Object value)
            throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            if (value != null) {
                ps.setObject(1, value);
            }
            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println("ID: " + rs.getInt("customer_id"));
                    System.out.println("Name: " + rs.getString("customer_name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("City: " + rs.getString("city"));
                    System.out.println("--------------------");
                }
                if (!found) {
                    System.out.println("No customers found!");
                }
            }
        }
    }
    public static void main(String[] args) {
        String url= "jdbc:mysql://localhost:3306/clgs";
                 String username="root";
                 String password= "sneha955";

        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url,username,password)){
            System.out.println("Database connected!");
            System.out.println("Enter Customer ID:");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Name:");
            String name = sc.nextLine();
            System.out.println("Enter Email:");
            String email = sc.nextLine();
            System.out.println("Enter Phone:");
            String phone = sc.nextLine();
            System.out.println("Enter City:");
            String city = sc.nextLine();
            String sql = "INSERT INTO customers "
                    + "(customer_id, customer_name, email, phone, city) "
                    + "VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, email);
                ps.setString(4, phone);
                ps.setString(5, city);
                ps.executeUpdate();
                System.out.println("Customer registered!");
            }
            System.out.println("\nAll Customers:");
            display(con, "SELECT * FROM customers", null);
            System.out.println("\nEnter ID to search:");
            int searchId = sc.nextInt();
            sc.nextLine();
            display(con,
                "SELECT * FROM customers WHERE customer_id = ?",
                searchId);
            System.out.println("\nEnter Phone to search:");
            String searchPhone = sc.nextLine();
            display(con,
                "SELECT * FROM customers WHERE phone = ?",
                searchPhone);
            System.out.println("\nEnter City to search:");
            String searchCity = sc.nextLine();
            display(con,
                "SELECT * FROM customers WHERE city = ?",
                searchCity);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}