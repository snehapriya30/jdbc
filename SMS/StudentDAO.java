package SMS;
import java.sql.*;

public class StudentDAO {

    public void insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
    "INSERT INTO students (student_id, student_name, department, email) VALUES(?,?,?,?)");
        ps.setInt(1, s.getStudentId());
        ps.setString(2, s.getStudentName());
        ps.setInt(3, s.getAge());
        ps.setString(4, s.getDepartment());
        ps.setString(5, s.getEmail());

        ps.executeUpdate();
        System.out.println("Student Inserted Successfully!");

        con.close();
    }

    public void displayStudents() throws Exception {
        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement().executeQuery(
            "SELECT * FROM students");

        while (rs.next()) {
            System.out.println(
                rs.getInt("studentId") + " " +
                rs.getString("studentName") + " " +
                rs.getInt("age") + " " +
                rs.getString("department") + " " +
                rs.getString("email"));
        }

        con.close();
    }
}
