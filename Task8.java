import java.sql.*;
import java.util.Scanner;
public class Task8{
    static final String URL = "jdbc:mysql://localhost:3306/clgs";
    static final String USER = "root";
    static final String PASSWORD = "sneha955";
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Database Connected!");
            int choice;
            do {
                System.out.println("\n1.Add Book  2.Display All  3.Search ID");
                System.out.println("4.Search Author  5.Category  6.Update Copies");
                System.out.println("7.Zero Copies  8.Exit");
                System.out.print("Choice: ");
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Book Name: ");
                        String name = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Category: ");
                        String category = sc.nextLine();
                        System.out.print("Copies: ");
                        int copies = sc.nextInt();
                        sc.nextLine();
                        execute(con, "INSERT INTO books VALUES(?,?,?,?,?)",
                                id, name, author, category, copies);
                        break;
                    case 2:
                        show(con, "SELECT * FROM books", null);
                        break;
                    case 3:
                        System.out.print("Book ID: ");
                        show(con, "SELECT * FROM books WHERE book_id=?", sc.nextInt());
                        sc.nextLine();
                        break;
                    case 4:
                        System.out.print("Author: ");
                        show(con, "SELECT * FROM books WHERE author LIKE ?",
                                "%" + sc.nextLine() + "%");
                        break;
                    case 5:
                        System.out.print("Category: ");
                        show(con, "SELECT * FROM books WHERE category=?", sc.nextLine());
                        break;
                    case 6:
                        System.out.print("Book ID: ");
                        int bid = sc.nextInt();
                        System.out.print("New Copies: ");
                        int newCopies = sc.nextInt();
                        sc.nextLine();
                        execute(con, "UPDATE books SET available_copies=? WHERE book_id=?",
                                newCopies, bid);
                        break;
                    case 7:
                        show(con, "SELECT * FROM books WHERE available_copies=0", null);
                        break;
                    case 8:
                        System.out.println("Program Closed!");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
            } while (choice != 8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    static void show(Connection con, String sql, Object value) throws SQLException {
        PreparedStatement ps = con.prepareStatement(sql);
        if (value != null) ps.setObject(1, value);
        display(ps.executeQuery());
    }
    static void execute(Connection con, String sql, Object... values) throws SQLException {
        PreparedStatement ps = con.prepareStatement(sql);
        for (int i = 0; i < values.length; i++)
            ps.setObject(i + 1, values[i]);
        ps.executeUpdate();
        System.out.println("Operation Successful!");
    }
    static void display(ResultSet rs) throws SQLException {
        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.println(rs.getInt("book_id") + " | "
                    + rs.getString("book_name") + " | "
                    + rs.getString("author") + " | "
                    + rs.getString("category") + " | "
                    + rs.getInt("available_copies"));
        }
        if (!found) System.out.println("No Books Found!");
    }
}