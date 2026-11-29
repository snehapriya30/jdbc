import java.sql.*;
import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String url="jdbc:mysql://localhost:3306/clgs";
        String username="root";
        String password="sneha955";
         try {
            Connection con = DriverManager.getConnection( url, username, password);
            System.out.println("Database connected successfully!");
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
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setString(5, email);
            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("\nStudent registered successfully!");
            }
            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n******Registered Students ******");
            while (rs.next()) {
                System.out.println("Student ID: " +
                    rs.getInt("student_id"));
                System.out.println("Student Name: " +
                    rs.getString("student_name"));
                System.out.println("Age: " +
                    rs.getInt("age"));
                System.out.println("Department: " +
                    rs.getString("department"));
                System.out.println("Email: " +
                    rs.getString("email"));
                System.out.println("*********************");
            }
            rs.close();
            st.close();
            ps.close();
            con.close();
            sc.close();
            System.out.println("Database connection closed.");
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
