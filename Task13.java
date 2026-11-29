import java.sql.*;
import java.util.Scanner;

public class Task13{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/ecommerce_db",
                "root",
                "sneha955"
            );

            System.out.println("Database Connected Successfully!");

            System.out.print("Enter Minimum Price: ");
            double min = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double max = sc.nextDouble();

            String sql = "SELECT product_name, price FROM product WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, min);
            ps.setDouble(2, max);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Products Within Price Range ---");

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getString("product_name") + " - " +
                    rs.getDouble("price")
                );
            }

            if (!found) {
                System.out.println("No Products Available in This Price Range!");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}

