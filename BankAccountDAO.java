package BankingSystem;
import java.sql.*;

public class BankAccountDAO {
    public void insert(BankAccount a, String type) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO bank_accounts VALUES(?,?,?,?)");

        ps.setInt(1, a.getAccountId());
        ps.setString(2, a.getCustomerName());
        ps.setString(3, type);
        ps.setDouble(4, a.getBalance());

        ps.executeUpdate();
        con.close();

        System.out.println("Account Created Successfully!");
    }

    public void search(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM bank_accounts WHERE accountId=?");

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            System.out.println("Account ID: " + rs.getInt(1));
            System.out.println("Customer: " + rs.getString(2));
            System.out.println("Type: " + rs.getString(3));
            System.out.println("Balance: " + rs.getDouble(4));
        } else {
            System.out.println("Account Not Found");
        }

        con.close();
    }

    public void deposit(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE bank_accounts SET balance=balance+? WHERE accountId=?");

        ps.setDouble(1, amount);
        ps.setInt(2, id);

        if (ps.executeUpdate() > 0)
            System.out.println("Deposit Successful!");
        else
            System.out.println("Account Not Found");

        con.close();
    }
    public void withdraw(int id, double amount) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE bank_accounts SET balance=balance-? WHERE accountId=? AND balance>=?");

        ps.setDouble(1, amount);
        ps.setInt(2, id);
        ps.setDouble(3, amount);

        if (ps.executeUpdate() > 0)
            System.out.println("Withdrawal Successful!");
        else
            System.out.println("Account Not Found or Insufficient Balance");

        con.close();
    }
}
