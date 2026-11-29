package Day6hw;
import java.sql.*;
import java.util.*;
public class CustomerDirectory {
    static class Customer {
        int id;
        String name, phone, city;
        Customer(int id, String name, String phone, String city) {
            this.id = id;
            this.name = name;
            this.phone = phone;
            this.city = city;
        }
        public String toString() {
            return id + " " + name + " " + phone + " " + city;
        }
    }
    public static void main(String[] args) {
        TreeMap<Integer, Customer> map = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/customer_db", "root", "sneha955")) {

            System.out.println("Database Connected Successfully!");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM customers");
            while (rs.next()) {
                Customer c = new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );
                map.put(c.id, c);
            }
            System.out.println("\nCustomer Details:");
            for (Customer c : map.values())
                System.out.println(c);
            System.out.print("\nEnter customer ID to search: ");
            int id = sc.nextInt();
            if (map.containsKey(id))
                System.out.println("Customer Found: " + map.get(id));
            else
                System.out.println("Customer Not Found");
            if (!map.isEmpty()) {
                System.out.println("\nFirst Customer: " + map.get(map.firstKey()));
                System.out.println("Last Customer: " + map.get(map.lastKey()));
            }
            System.out.print("\nEnter customer ID to update: ");
            int uid = sc.nextInt();
            sc.nextLine();
            if (map.containsKey(uid)) {
                System.out.print("Enter new phone number: ");
                String phone = sc.nextLine();
                PreparedStatement ps = con.prepareStatement(
                    "UPDATE customers SET phone_number=? WHERE customer_id=?");
                ps.setString(1, phone);
                ps.setInt(2, uid);
                if (ps.executeUpdate() > 0) {
                    map.get(uid).phone = phone;
                    System.out.println("Phone Number Updated Successfully!");
                }
            } else {
                System.out.println("Customer Not Found");
            }
            System.out.println("\nUpdated Customer Details:");
            for (Map.Entry<Integer, Customer> e : map.entrySet())
                System.out.println(e.getKey() + " : " + e.getValue());
            System.out.println("\nTotal Customers: " + map.size());
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}