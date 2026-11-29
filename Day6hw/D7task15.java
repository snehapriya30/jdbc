package Day6hw;
import java.sql.*;
import java.util.*;
public class D7task15 {
    public static void main(String[] args) {
        LinkedHashSet<String> students = new LinkedHashSet<>();
        Scanner sc = new Scanner(System.in);
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db", "root", "sneha955")) {
            System.out.println("Database Connected Successfully!");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT student_name FROM students");
            while (rs.next())
                students.add(rs.getString("student_name"));
            System.out.println("\nStudent Names: " + students);
            System.out.print("\nEnter student name to search: ");
            String search = sc.nextLine();
            System.out.println(students.contains(search) ? "Student Found" : "Student Not Found");
            System.out.print("\nEnter new student name: ");
            String name = sc.nextLine();
            students.add(name);
            System.out.println("Student Added: " + students);
            System.out.print("\nEnter student name to remove: ");
            String remove = sc.nextLine();
            students.remove(remove);
            System.out.println("Student Removed: " + students);
            System.out.println("\nUnique Student Names:");
            for (String s : students)
                System.out.println(s);
            System.out.println("\nTotal Unique Students: " + students.size());
        } catch (Exception e) {
            System.out.println(e);
        }
        sc.close();
    }
}
