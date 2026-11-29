
import java.sql.*;

public class Task19 {
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/purchase_db", "root", "sneha955")) {

            System.out.println("Database Connected Successfully!");

            String query = "SELECT c.customer_name, p.product_name, " +
                    "o.quantity, p.price, (o.quantity*p.price) AS total " +
                    "FROM customers c JOIN orders o ON c.customer_id=o.customer_id " +
                    "JOIN products p ON o.product_id=p.product_id";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Customer Purchase Details ---");
            while (rs.next()) {
                System.out.println(rs.getString("customer_name") + "  " +
                    rs.getString("product_name") + "  " +
                    rs.getInt("quantity") + "  " +
                    rs.getDouble("price") + "  " +
                    rs.getDouble("total"));
            }

            System.out.println("\n--- All Customers ---");
            query = "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                    "FROM customers c LEFT JOIN orders o " +
                    "ON c.customer_id=o.customer_id " +
                    "GROUP BY c.customer_id, c.customer_name";

            rs = st.executeQuery(query);
            while (rs.next()) {
                System.out.println(rs.getString("customer_name") +
                    " - Orders: " + rs.getInt("total_orders"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
