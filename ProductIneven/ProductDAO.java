package ProductIneven;
import java.sql.*;

public class ProductDAO implements ProductOperations {

    public void addProduct(Product p) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO products VALUES(?,?,?,?,?)");

        ps.setInt(1, p.getProductId());
        ps.setString(2, p.getProductName());
        ps.setString(3, p.getCategory());
        ps.setDouble(4, p.getPrice());
        ps.setInt(5, p.getStockQuantity());

        ps.executeUpdate();
        con.close();
        System.out.println("Product Added!");
    }

    public void viewProducts() throws Exception {
        Connection con = DBConnection.getConnection();
        ResultSet rs = con.createStatement().executeQuery(
            "SELECT * FROM products");

        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getDouble(4) +
                " " + rs.getInt(5));

        con.close();
    }
    public void searchProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM products WHERE productId=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getDouble(4) +
                " " + rs.getInt(5));
        else
            System.out.println("Product Not Found");

        con.close();
    }

    public void updateProduct(int id, double price, int stock) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE products SET price=?, stockQuantity=? WHERE productId=?");

        ps.setDouble(1, price);
        ps.setInt(2, stock);
        ps.setInt(3, id);

        if (ps.executeUpdate() > 0)
            System.out.println("Product Updated!");
        else
            System.out.println("Product Not Found");

        con.close();
    }

    public void deleteProduct(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM products WHERE productId=?");
        ps.setInt(1, id);

        if (ps.executeUpdate() > 0)
            System.out.println("Product Deleted!");
        else
            System.out.println("Product Not Found");

        con.close();
    }

    public void lowStock() throws Exception {
        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement().executeQuery(
            "SELECT * FROM products WHERE stockQuantity < 10");

        System.out.println("\nLow Stock Products:");
        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " Stock: " + rs.getInt(5));

        con.close();
    }
}
