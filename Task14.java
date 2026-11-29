import java.sql.*;
import java.util.Scanner;
public class Task14{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            int ch;
            do {
                System.out.println("\n1.Department Employees 2.Count by Department");
                System.out.println("3.Average Salary 4.Exit");
                System.out.print("Choice: ");
                ch = sc.nextInt();
                switch (ch) {
                    case 1:
                        sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();
                        PreparedStatement ps = con.prepareStatement(
                            "SELECT * FROM employee WHERE department=?");
                        ps.setString(1, dept);
                        ResultSet rs = ps.executeQuery();
                        System.out.println("ID\tName\tDepartment\tSalary");
                        boolean found = false;
                        while (rs.next()) {
                            found = true;
                            System.out.println(rs.getInt(1)+"\t"+
                                rs.getString(2)+"\t"+rs.getString(3)+"\t"+
                                rs.getDouble(4));
                        }
                        if (!found) System.out.println("No Employees Found!");
                        break;
                    case 2:
                        rs = con.createStatement().executeQuery(
                            "SELECT department, COUNT(*) FROM employee GROUP BY department");
                        while (rs.next())
                            System.out.println(rs.getString(1)+" : "+rs.getInt(2));
                        break;
                    case 3:
                        rs = con.createStatement().executeQuery(
                            "SELECT AVG(salary) FROM employee");
                        rs.next();
                        System.out.println("Average Salary: "+rs.getDouble(1));
                        break;
                    case 4: System.out.println("Program Closed."); break;
                    default: System.out.println("Invalid Choice!");
                }
            } while (ch != 4);
        } catch (Exception e) { e.printStackTrace(); }
    }
}
