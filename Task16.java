
import java.sql.*;
import java.util.Scanner;

public class Task16 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/login_db", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            int ch;
            do {
                System.out.println("\n1.Register 2.Login 3.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();
                switch (ch) {
                    case 1: register(con); break;
                    case 2: login(con); break;
                    case 3: System.out.println("Program Closed."); break;
                    default: System.out.println("Invalid Choice!");
                }
            } while (ch != 3);
        } catch (Exception e) { e.printStackTrace(); }
    }

    static void register(Connection con) throws SQLException {
        System.out.print("User ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Username: ");
        String name = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO users VALUES(?,?,?,?)");
        ps.setInt(1, id); ps.setString(2, name);
        ps.setString(3, pass); ps.setString(4, email);
        System.out.println(ps.executeUpdate() > 0 ?
            "Registration Successful!" : "Registration Failed!");
    }

    static void login(Connection con) throws SQLException {
        sc.nextLine();
        System.out.print("Username: ");
        String name = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM users WHERE username=? AND password=?");
        ps.setString(1, name);
        ps.setString(2, pass);
        ResultSet rs = ps.executeQuery();

        System.out.println(rs.next() ?
            "Login Successful!" : "Invalid Credentials!");
    }
}
