package Day6hw;
import java.sql.*;
import java.util.HashSet;
import java.util.Scanner;

public class D7task13{
    static HashSet<String> categories = new HashSet<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shop_db", "root", "sneha955")) {

            System.out.println("Database Connected!");
            load(con);

            int ch;
            do {
                System.out.println("\n1.Display  2.Search  3.Add  4.Remove  5.Size  6.Exit");
                ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        for (String c : categories)
                            System.out.println(c);
                        break;

                    case 2:
                        sc.nextLine();
                        System.out.print("Enter Category: ");
                        System.out.println(categories.contains(sc.nextLine())
                                ? "Category Exists" : "Not Found");
                        break;

                    case 3:
                        add(con);
                        break;

                    case 4:
                        sc.nextLine();
                        System.out.print("Enter Category: ");
                        System.out.println(categories.remove(sc.nextLine())
                                ? "Removed Successfully" : "Not Found");
                        break;

                    case 5:
                        System.out.println("Total Categories: " + categories.size());
                        break;

                    case 6:
                        System.out.println("Program Closed");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }
            } while (ch != 6);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    static void load(Connection con) throws SQLException {
        ResultSet rs = con.createStatement().executeQuery("SELECT category FROM products");
        while (rs.next())
            categories.add(rs.getString(1));
    }

    static void add(Connection con) throws SQLException {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Category: ");
        String cat = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        PreparedStatement ps = con.prepareStatement("INSERT INTO products VALUES(?,?,?,?)");
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, cat);
        ps.setDouble(4, price);

        if (ps.executeUpdate() > 0) {
            categories.add(cat);
            System.out.println("Product Added Successfully");
        }
    }
}