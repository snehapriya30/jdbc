package set2;
import java.sql.*;
import java.util.Scanner;
public class EmployeeManagement {
    static Scanner sc = new Scanner(System.in);
    public static void addEmployee() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();
            System.out.print("Enter Department: ");
            String department = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, designation);
            ps.setString(4, department);
            ps.setDouble(5, salary);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee Added Successfully!");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void viewEmployees() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM employees";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n--- Employee Details ---");
            while (rs.next()) {
                System.out.println("Employee ID: " +
                        rs.getInt("employee_id"));
                System.out.println("Employee Name: " +
                        rs.getString("employee_name"));
                System.out.println("Designation: " +
                        rs.getString("designation"));
                System.out.println("Department: " +
                        rs.getString("department"));
                System.out.println("Salary: " +
                        rs.getDouble("salary"));
                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void updateEmployee() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "UPDATE employees SET salary = ? WHERE employee_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee Salary Updated Successfully!");
            } else {
                System.out.println("Employee Not Found!");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void deleteEmployee() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "DELETE FROM employees WHERE employee_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Employee ID to Delete: ");
            int id = sc.nextInt();
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee Deleted Successfully!");
            } else {
                System.out.println("Employee Not Found!");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        int c;
        do {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            c = sc.nextInt();
            switch (c) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    updateEmployee();
                    break;
                case 4:
                    deleteEmployee();
                    break;
                case 5:
                    System.out.println("Exiting Application...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (c != 5);
    }
}