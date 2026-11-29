import java.sql.*;
import java.util.Scanner;
public class Task12 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/electricity", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            int ch;
            do {
                System.out.println("\n1.Insert 2.Display 3.Search 4.Unpaid");
                System.out.println("5.More than 200 units 6.Update 7.Total Unpaid 8.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();
                switch (ch) {
                    case 1: insert(con); break;
                    case 2: show(con, "SELECT * FROM electricity_bills"); break;
                    case 3:
                        System.out.print("Bill ID: ");
                        show(con, "SELECT * FROM electricity_bills WHERE bill_id=" + sc.nextInt());
                        break;
                    case 4: show(con, "SELECT * FROM electricity_bills WHERE payment_status='Unpaid'"); break;
                    case 5: show(con, "SELECT * FROM electricity_bills WHERE units_consumed>200"); break;
                    case 6:
                        System.out.print("Bill ID: ");
                        PreparedStatement ps = con.prepareStatement(
                            "UPDATE electricity_bills SET payment_status='Paid' WHERE bill_id=?");
                        ps.setInt(1, sc.nextInt());
                        System.out.println(ps.executeUpdate() > 0 ? "Updated!" : "Bill Not Found!");
                        break;
                    case 7:
                        ResultSet rs = con.createStatement().executeQuery(
                            "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status='Unpaid'");
                        rs.next();
                        System.out.println("Total Unpaid: " + rs.getDouble("total"));
                        break;
                    case 8: System.out.println("Closed."); break;
                    default: System.out.println("Invalid Choice!");
                }
            } while (ch != 8);
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void insert(Connection con) throws SQLException {
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Bill ID, Units, Amount: ");
        int id = sc.nextInt(), units = sc.nextInt();
        double amount = sc.nextDouble();
        System.out.print("Status (Paid/Unpaid): ");
        sc.nextLine();
        String status = sc.nextLine();
        PreparedStatement ps = con.prepareStatement("INSERT INTO electricity_bills VALUES(?,?,?,?,?)");
        ps.setInt(1,id); ps.setString(2,name); ps.setInt(3,units);
        ps.setDouble(4,amount); ps.setString(5,status);
        System.out.println(ps.executeUpdate() > 0 ? "Inserted!" : "Failed!");
    }

    static void show(Connection con, String sql) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery(sql);
        System.out.println("ID\tName\tUnits\tAmount\tStatus");
        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+
                rs.getInt(3)+"\t"+rs.getDouble(4)+"\t"+rs.getString(5));
        }
        if (!found) System.out.println("No Records Found!");
    }
}
