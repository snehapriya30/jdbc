import java.sql.*;
import java.util.*;
public class Task7 {
    static Scanner sc = new Scanner(System.in);
    static String url = "jdbc:mysql://localhost:3306/clgs";
    static String user = "root", pass = "sneha955";
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            int ch;
            do {
                System.out.println("\n1.Create  2.Display  3.Search");
                System.out.println("4.Deposit  5.Withdraw  6.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();
                switch (ch) {
                    case 1 -> create(con);
                    case 2 -> display(con);
                    case 3 -> search(con);
                    case 4 -> update(con, true);
                    case 5 -> update(con, false);
                    case 6 -> System.out.println("Thank You!");
                    default -> System.out.println("Invalid Choice");
                }
            } while (ch != 6);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void create(Connection c) throws Exception {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Type: ");
        String type = sc.nextLine();
        System.out.print("Balance: ");
        double b = sc.nextDouble();
        if (b < 0) return;
        PreparedStatement p = c.prepareStatement(
            "INSERT INTO bank_accounts VALUES(?,?,?,?)");
        p.setInt(1, id);
        p.setString(2, name);
        p.setString(3, type);
        p.setDouble(4, b);
        p.executeUpdate();
        System.out.println("Account Created");
    }
    static void display(Connection c) throws Exception {
        ResultSet r = c.createStatement().executeQuery(
            "SELECT * FROM bank_accounts");
        while (r.next())
            System.out.println(r.getInt(1) + " " + r.getString(2)
                + " " + r.getString(3) + " " + r.getDouble(4));
    }
    static void search(Connection c) throws Exception {
        System.out.print("Account ID: ");
        int id = sc.nextInt();
        PreparedStatement p = c.prepareStatement(
            "SELECT * FROM bank_accounts WHERE account_id=?");
        p.setInt(1, id);
        ResultSet r = p.executeQuery();
        if (r.next())
            System.out.println(r.getInt(1) + " " + r.getString(2)
                + " " + r.getString(3) + " " + r.getDouble(4));
        else
            System.out.println("Account Not Found");
    }
    static void update(Connection c, boolean deposit) throws Exception {
        System.out.print("Account ID: ");
        int id = sc.nextInt();
        System.out.print("Amount: ");
        double amount = sc.nextDouble();
        if (amount <= 0) return;
        String sql = deposit
            ? "UPDATE bank_accounts SET balance=balance+? WHERE account_id=?"
            : "UPDATE bank_accounts SET balance=balance-? WHERE account_id=? AND balance>=?";
        PreparedStatement p = c.prepareStatement(sql);
        p.setDouble(1, amount);
        p.setInt(2, id);
        if (!deposit) p.setDouble(3, amount);
        if (p.executeUpdate() > 0)
            System.out.println("Transaction Successful");
        else
            System.out.println("Account Not Found or Insufficient Balance");
    }
}