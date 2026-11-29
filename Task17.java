import java.sql.*;
import java.util.Scanner;

public class Task17 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/customer_db", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM customer WHERE customer_id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Name: " + rs.getString("customer_name"));
                System.out.println("Existing Email: " + rs.getString("email"));
                System.out.println("Existing Phone: " + rs.getString("phone"));

                System.out.print("New Email: ");
                String email = sc.nextLine();
                System.out.print("New Phone: ");
                String phone = sc.nextLine();

                ps = con.prepareStatement(
                    "UPDATE customer SET email=?, phone=? WHERE customer_id=?");
                ps.setString(1, email);
                ps.setString(2, phone);
                ps.setInt(3, id);

                System.out.println(ps.executeUpdate() > 0 ?
                    "Customer Updated Successfully!" : "Update Failed!");

                ps = con.prepareStatement(
                    "SELECT * FROM customer WHERE customer_id=?");
                ps.setInt(1, id);
                rs = ps.executeQuery();

                if (rs.next()) {
                    System.out.println("\n--- Updated Details ---");
                    System.out.println("ID: " + rs.getInt(1));
                    System.out.println("Name: " + rs.getString(2));
                    System.out.println("Email: " + rs.getString(3));
                    System.out.println("Phone: " + rs.getString(4));
                }
            } else {
                System.out.println("Customer Not Found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
