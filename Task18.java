import java.sql.*;
import java.util.Scanner;

public class Task18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sales_db", "root", "sneha955")) {

            System.out.println("Database Connected Successfully!");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM sales");

            System.out.println("\n--- All Sales Records ---");
            while (rs.next()) {
                System.out.println(rs.getInt("sale_id") + "  " +
                    rs.getString("product_name") + "  " +
                    rs.getDate("sale_date") + "  " +
                    rs.getDouble("amount"));
            }

            String[] queries = {
                "SELECT SUM(amount) FROM sales",
                "SELECT AVG(amount) FROM sales",
                "SELECT MAX(amount) FROM sales",
                "SELECT MIN(amount) FROM sales",
                "SELECT COUNT(*) FROM sales"
            };

            String[] labels = {
                "Total Revenue: ",
                "Average Sales: ",
                "Highest Sale: ",
                "Lowest Sale: ",
                "Total Transactions: "
            };

            System.out.println("\n--- Sales Summary ---");
            for (int i = 0; i < queries.length; i++) {
                rs = st.executeQuery(queries[i]);
                rs.next();
                System.out.println(labels[i] + rs.getDouble(1));
            }

            System.out.print("\nEnter date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM sales WHERE sale_date = ?");
            ps.setDate(1, Date.valueOf(date));
            rs = ps.executeQuery();

            System.out.println("\n--- Sales on " + date + " ---");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(rs.getInt("sale_id") + "  " +
                    rs.getString("product_name") + "  " +
                    rs.getDate("sale_date") + "  " +
                    rs.getDouble("amount"));
            }

            if (!found)
                System.out.println("No sales found on this date.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
