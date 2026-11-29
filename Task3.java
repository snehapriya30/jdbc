import java.sql.*;
import java.util.Scanner;
public class Task3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/clgs", "root", "sneha955");
            System.out.println("Database Connected!");
            int ch;
            do {
                System.out.println("\n1.Insert Product");
                System.out.println("2.Display Products");
                System.out.println("3.Search by ID");
                System.out.println("4.Search by Category");
                System.out.println("5.Low Stock Products");
                System.out.println("6.Total Products");
                System.out.println("7.Exit");
                System.out.print("Enter choice: ");
                ch = sc.nextInt();
                sc.nextLine();
                if (ch == 1) {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Category: ");
                    String cat = sc.nextLine();
                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter Stock: ");
                    int stock = sc.nextInt();
                    PreparedStatement ps = con.prepareStatement("INSERT INTO products VALUES(?,?,?,?,?)");
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, cat);
                    ps.setDouble(4, price);
                    ps.setInt(5, stock);
                    ps.executeUpdate();
                    System.out.println("Product Inserted Successfully!");
                    ps.close();
                }
                else if (ch >= 2 && ch <= 5) {
                    String sql = "";
                    if (ch == 2)
                        sql = "SELECT * FROM products";
                    else if (ch == 3) {
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        sql = "SELECT * FROM products WHERE product_id = " + id;
                    }
                    else if (ch == 4) {
                        System.out.print("Enter Category: ");
                        String cat = sc.nextLine();
                        sql = "SELECT * FROM products WHERE category = '" + cat + "'";
                    }
                    else
                        sql = "SELECT * FROM products WHERE stock_quantity < 10";
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(sql);
                    while (rs.next()) {
                        System.out.println("ID: " + rs.getInt(1));
                        System.out.println("Name: " + rs.getString(2));
                        System.out.println("Category: " + rs.getString(3));
                        System.out.println("Price: " + rs.getDouble(4));
                        System.out.println("Stock: " + rs.getInt(5));
                        System.out.println("----------------");
                    }
                    rs.close();
                    st.close();
                }
                else if (ch == 6) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery(
                        "SELECT COUNT(*) FROM products");
                    rs.next();
                    System.out.println("Total Products: " + rs.getInt(1));
                    rs.close();
                    st.close();
                }
                else if (ch == 7)
                    System.out.println("Thank You!");
                else
                    System.out.println("Invalid Choice!");

            } while (ch != 7);
            con.close();
            sc.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
