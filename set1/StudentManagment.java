package set1;
import java.sql.*;
import java.util.Scanner;
public class StudentManagment {
    static Scanner sc = new Scanner(System.in);
    public static void addStudent() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Department: ");
            String department = sc.nextLine();
            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setDouble(5, marks);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void displayStudents() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n*------------ Student Details ------------*");
            while (rs.next()) {
                System.out.println("Student ID: " +
                        rs.getInt("student_id"));
                System.out.println("Student Name: " +
                        rs.getString("student_name"));
                System.out.println("Age: " +
                        rs.getInt("age"));
                System.out.println("Department: " +
                        rs.getString("department"));
                System.out.println("Marks: " +
                        rs.getDouble("marks"));
                System.out.println("              ");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void updateStudent() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "UPDATE students SET marks = ? WHERE student_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();
            ps.setDouble(1, marks);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Marks Updated Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void deleteStudent() {
        try (Connection con = DBConnection.getConnection()) {
            String query = "DELETE FROM students WHERE student_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student Not Found!");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n____________Student Management System____________");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting Application...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
    }
}