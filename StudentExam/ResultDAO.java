package StudentExam;
import java.sql.*;

public class ResultDAO implements Resultoperations {

    Connection con;

    public ResultDAO() throws SQLException {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/exam_db", "root", "sneha955"
        );
    }
    public void insertResult(StudentResult s) throws SQLException {
        String sql = "INSERT INTO exam_results VALUES(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, s.getResultId());
        ps.setInt(2, s.getStudentId());
        ps.setString(3, s.getStudentName());
        ps.setString(4, s.getSubject());
        ps.setInt(5, s.getMarks());
        ps.setString(6, s.getResult());

        ps.executeUpdate();
        System.out.println("Result Inserted Successfully!");
    }
    public void retrieveResult(int studentId) throws SQLException {
        String sql = "SELECT * FROM exam_results WHERE studentId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, studentId);
        ResultSet rs = ps.executeQuery();

        boolean found = false;

        while (rs.next()) {
            found = true;
            System.out.println(
                rs.getInt("resultId") + " " +
                rs.getInt("studentId") + " " +
                rs.getString("studentName") + " " +
                rs.getString("subject") + " " +
                rs.getInt("marks") + " " +
                rs.getString("result")
            );
        }

        if (!found) {
            System.out.println("Student Result Not Found!");
        }
    }
    public void updateMarks(int resultId, int marks) throws SQLException {
        String result = marks >= 35 ? "Pass" : "Fail";

        String sql = "UPDATE exam_results SET marks=?, result=? WHERE resultId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, marks);
        ps.setString(2, result);
        ps.setInt(3, resultId);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Marks Updated Successfully!");
        else
            System.out.println("Result ID Not Found!");
    }
    public void displayAbove80() throws SQLException {
        String sql = "SELECT * FROM exam_results WHERE marks > 80";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getString("studentName") + " - " +
                rs.getString("subject") + " - " +
                rs.getInt("marks")
            );
        }
    }
    public void averageMarks() throws SQLException {
        String sql = "SELECT AVG(marks) AS averageMarks FROM exam_results";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            System.out.println("Average Marks: " +
                    rs.getDouble("averageMarks"));
        }
    }
    public void highestMarks() throws SQLException {
        String sql = "SELECT MAX(marks) AS highestMarks FROM exam_results";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            System.out.println("Highest Marks: " +
                    rs.getInt("highestMarks"));
        }
    }
}