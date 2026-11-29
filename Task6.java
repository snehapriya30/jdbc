import java.sql.*;
import java.util.Scanner;
public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db",
                "root",
                "root"
            );
            String selectQuery = "SELECT * FROM employee";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(selectQuery);
            System.out.println("Employee Details:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("emp_id") + " " +
                    rs.getString("emp_name") + " " +
                    rs.getString("department") + " " +
                    rs.getDouble("salary")
                );
            }
            System.out.print("\nEnter Employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();
            String updateQuery ="UPDATE employee SET salary = ? WHERE emp_id = ?";
            PreparedStatement ps = con.prepareStatement(updateQuery);
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSalary Updated Successfully!");
                String displayQuery =
                    "SELECT * FROM employee WHERE emp_id = ?";
                PreparedStatement ps2 =
                    con.prepareStatement(displayQuery);
                ps2.setInt(1, id);
                ResultSet rs2 = ps2.executeQuery();
                if (rs2.next()) {
                    System.out.println("\nUpdated Employee Details:");
                    System.out.println("Employee ID: " +
                        rs2.getInt("emp_id"));
                    System.out.println("Employee Name: " +
                        rs2.getString("emp_name"));
                    System.out.println("Department: " +
                        rs2.getString("department"));
                    System.out.println("Salary: " +
                        rs2.getDouble("salary"));
                }
                rs2.close();
                ps2.close();
            } else {
                System.out.println("Employee ID does not exist!");
            }
            rs.close();
            st.close();
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
}