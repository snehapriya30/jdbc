package Day6hw;
import java.sql.*;
import java.util.*;

public class D7task17 {
    public static void main(String[] args) {
        TreeMap<Integer, Double> map = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db", "root", "sneha955")) {

            System.out.println("Database Connected Successfully!");
            ResultSet rs = con.createStatement().executeQuery(
                    "SELECT * FROM employees");

            while (rs.next()) {
                map.put(rs.getInt("employee_id"), rs.getDouble("salary"));
            }
            System.out.println("\nEmployee Salaries:");
            map.forEach((id, salary) ->
                    System.out.println(id + " : ₹" + salary));
            System.out.print("\nEnter employee ID to search: ");
            int id = sc.nextInt();

            if (map.containsKey(id))
                System.out.println("Salary: ₹" + map.get(id));
            else
                System.out.println("Employee Not Found");
            if (!map.isEmpty()) {
                System.out.println("\nHighest Salary: ₹" +
                        Collections.max(map.values()));
                System.out.println("Lowest Salary: ₹" +
                        Collections.min(map.values()));
                double avg = map.values().stream()
                        .mapToDouble(Double::doubleValue).average().orElse(0);

                System.out.println("Average Salary: ₹" + avg);
            }
            System.out.println("\nEmployees earning above ₹50000:");
            map.forEach((key, value) -> {
                if (value > 50000)
                    System.out.println(key + " : ₹" + value);
            });
            System.out.print("\nEnter employee ID to update: ");
            int uid = sc.nextInt();

            if (map.containsKey(uid)) {
                System.out.print("Enter new salary: ");
                double salary = sc.nextDouble();

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE employees SET salary=? WHERE employee_id=?");

                ps.setDouble(1, salary);
                ps.setInt(2, uid);

                if (ps.executeUpdate() > 0) {
                    map.put(uid, salary);
                    System.out.println("Salary Updated Successfully!");
                }
            } else {
                System.out.println("Employee Not Found");
            }
            System.out.println("\nFinal Employee Salary Records:");
            map.forEach((key, value) ->
                    System.out.println(key + " : ₹" + value));

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}