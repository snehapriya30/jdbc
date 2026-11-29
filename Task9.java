import java.sql.*;
import java.util.Scanner;
public class Task9 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping_db", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            int choice;
            do {
                System.out.println("\n1.Insert Order  2.Display All  3.Search ID");
                System.out.println("4.Customer Orders  5.Update Status  6.Pending Orders");
                System.out.println("7.Delete Cancelled  8.Exit");
                System.out.print("Choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Order ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Product Name: ");
                        String product = sc.nextLine();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        System.out.print("Total Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Status: ");
                        String status = sc.nextLine();
                        execute(con, "INSERT INTO orders VALUES(?,?,?,?,?,?)",
                                id, name, product, qty, amount, status);
                        break;
                    case 2:
                        display(con, "SELECT * FROM orders", null);
                        break;
                    case 3:
                        System.out.print("Order ID: ");
                        display(con, "SELECT * FROM orders WHERE order_id=?", sc.nextInt());
                        sc.nextLine();
                        break;
                    case 4:
                        System.out.print("Customer Name: ");
                        display(con, "SELECT * FROM orders WHERE customer_name=?",
                                sc.nextLine());
                        break;
                    case 5:
                        System.out.print("Order ID: ");
                        int uid = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Status: ");
                        String s = sc.nextLine();
                        execute(con, "UPDATE orders SET order_status=? WHERE order_id=?",
                                s, uid);
                        break;
                    case 6:
                        display(con, "SELECT * FROM orders WHERE order_status='Pending'", null);
                        break;
                    case 7:
                        System.out.print("Order ID: ");
                        execute(con, "DELETE FROM orders WHERE order_id=? AND order_status='Cancelled'",
                                sc.nextInt());
                        sc.nextLine();
                        break;
                    case 8:
                        System.out.println("Program Terminated!");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
            } while (choice != 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void execute(Connection con, String sql, Object... values) throws SQLException {
        PreparedStatement ps = con.prepareStatement(sql);
        for (int i = 0; i < values.length; i++)
            ps.setObject(i + 1, values[i]);
        int rows = ps.executeUpdate();
        System.out.println(rows + " Record(s) Affected!");
        ps.close();
    }
    static void display(Connection con, String sql, Object value) throws SQLException {
        PreparedStatement ps = con.prepareStatement(sql);
        if (value != null) ps.setObject(1, value);
        ResultSet rs = ps.executeQuery();
        while (rs.next())
            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | "
                    + rs.getString(3) + " | " + rs.getInt(4) + " | "
                    + rs.getDouble(5) + " | " + rs.getString(6));
        rs.close();
        ps.close();
    }
}