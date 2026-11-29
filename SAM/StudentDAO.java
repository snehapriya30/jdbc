package SAM;

import java.sql.*;
import java.util.*;
import SAM.*;
import SAM.DBConnection;

public class StudentDAO {

    public ArrayList<Student> getStudents() throws Exception {
        ArrayList<Student> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");

        while (rs.next())
            list.add(new Student(rs.getInt(1), rs.getString(2),
                    rs.getString(3), rs.getInt(4)));

        con.close();
        return list;
    }

    public ArrayList<StudentMarks> getMarks() throws Exception {
        ArrayList<StudentMarks> list = new ArrayList<>();
        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM marks");

        while (rs.next())
            list.add(new StudentMarks(rs.getInt(1), rs.getInt(2),
                    rs.getString(3), rs.getInt(4)));

        con.close();
        return list;
    }

    public void insertStudent(Student s) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students VALUES(?,?,?,?)");

        ps.setInt(1, s.getId());
        ps.setString(2, s.getName());
        ps.setString(3, s.getDepartment());
        ps.setInt(4, 20);

        ps.executeUpdate();
        con.close();
    }

    public void updateMarks(int id, int marks) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "UPDATE marks SET marks=? WHERE mark_id=?");

        ps.setInt(1, marks);
        ps.setInt(2, id);
        ps.executeUpdate();
        con.close();
    }

    public void deleteStudent(int id) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "DELETE FROM students WHERE student_id=?");

        ps.setInt(1, id);
        ps.executeUpdate();
        con.close();
    }
}