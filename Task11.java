import java.sql.*;
import java.util.Scanner;
public class Task11 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String url="jdbc:mysql://localhost:3306/college_db";
        String username="root";
        String password="sneha955";
        try {
            Connection con=DriverManager.getConnection(url, username, password);
            System.out.println("Database connceted sucessfully.");
            System.out.println("\n All students");
            displayStudents(con);
            System.out.println("\n enter Student id to delete:");
            int id=sc.nextInt();
            String sql="delete from student where student_id=?";
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setInt(1, id);
            int rows=ps.executeUpdate();
                        if (rows > 0) {
                System.out.println("\nStudent record deleted successfully!");
            } else {
                System.out.println("\nNo record was deleted. Student ID not found.");
            }
            System.out.println("\n--- Remaining Students ---");
            displayStudents(con);
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        sc.close();
    }
    static void displayStudents(Connection con) throws SQLException {
        String sql = "SELECT * FROM student";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        System.out.println("ID\tName\t\tDepartment\tYear");
        while (rs.next()) {
            System.out.println(
                rs.getInt("student_id") + "\t" +
                rs.getString("student_name") + "\t\t" +
                rs.getString("department") + "\t\t" +
                rs.getInt("year_of_study")
            );
        }
        rs.close();
        st.close();
    }
}

