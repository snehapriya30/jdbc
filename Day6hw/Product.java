package Day6hw;
import java.sql.*;
import java.util.*;
public class Product {
    int id, stock;
    String name;
    double price;
    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    public String toString() {
        return id + " " + name + " ₹" + price + " Stock: " + stock;
    }
    public static void main(String[] args) {
        ArrayList<Product> list = new ArrayList<>();
        HashMap<Integer, Double> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/product_db", "root", "sneha955")) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM products");
            while (rs.next()) {
                Product p = new Product(rs.getInt(1), rs.getString(2),
                        rs.getDouble(3), rs.getInt(4));
                list.add(p);
                map.put(p.id, p.price);
            }
            System.out.println("All Products:");
            list.forEach(System.out::println);
            System.out.print("Enter product ID to search: ");
            int id = sc.nextInt();
            System.out.println(map.containsKey(id) ? "Price: ₹" + map.get(id) : "Not Found");
            System.out.println("\nProducts above ₹5000:");
            for (Product p : list)
                if (p.price > 5000) System.out.println(p);
            System.out.print("\nEnter ID to update: ");
            int uid = sc.nextInt();
            for (Product p : list) {
                if (p.id == uid) {
                    System.out.print("Enter new price: ");
                    double price = sc.nextDouble();
                    PreparedStatement ps = con.prepareStatement(
                            "UPDATE products SET price=? WHERE product_id=?");
                    ps.setDouble(1, price);
                    ps.setInt(2, uid);
                    if (ps.executeUpdate() > 0) {
                        p.price = price;
                        map.put(uid, price);
                        System.out.println("Price Updated Successfully!");
                    }
                    break;
                }
            }
            System.out.println("\nFinal Product List:");
            list.forEach(System.out::println);
            System.out.println("HashMap: " + map);
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}