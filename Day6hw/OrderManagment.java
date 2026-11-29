package Day6hw;
import java.sql.*;
import java.util.*;

public class OrderManagment {

    static class Order {
        int id;
        String customer, product, status;
        double amount;

        Order(int id, String customer, String product, double amount, String status) {
            this.id = id;
            this.customer = customer;
            this.product = product;
            this.amount = amount;
            this.status = status;
        }

        public String toString() {
            return id + " " + customer + " " + product + " " + amount + " " + status;
        }
    }

    public static void main(String[] args) {
        LinkedHashMap<Integer, Order> orders = new LinkedHashMap<>();
        LinkedList<Order> pending = new LinkedList<>();

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/order_db", "root", "sneha955")) {

            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM orders");

            while (rs.next()) {
                Order o = new Order(rs.getInt(1), rs.getString(2),
                        rs.getString(3), rs.getDouble(4), rs.getString(5));

                orders.put(o.id, o);

                if (o.status.equalsIgnoreCase("Pending"))
                    pending.add(o);
            }

            System.out.println("All Orders:");
            orders.values().forEach(System.out::println);

            System.out.println("\nPending Orders:");
            pending.forEach(System.out::println);

            if (!pending.isEmpty()) {
                Order o = pending.removeFirst();

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE orders SET order_status=? WHERE order_id=?");

                ps.setString(1, "Completed");
                ps.setInt(2, o.id);

                ps.executeUpdate();
                o.status = "Completed";

                System.out.println("\nProcessed Order: " + o);
            }

            System.out.println("\nRemaining Pending Orders:");
            pending.forEach(System.out::println);

            System.out.println("\nFinal All Orders:");
            orders.values().forEach(System.out::println);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

