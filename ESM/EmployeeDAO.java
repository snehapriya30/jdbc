package ESM;
import java.sql.*;
public class EmployeeDAO {
    public void insertEmployee(Employee e) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees VALUES(?,?,?,?,?)");

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setString(3, e.getDesignation());
        ps.setDouble(4, e.getSalary());
        ps.setString(5, e.getDepartment());

        ps.executeUpdate();
        System.out.println("Employee Inserted Successfully!");
        con.close();
    }
    public void searchEmployee(int id) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM employees WHERE employeeId=?");
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getDouble(4) +
                " " + rs.getString(5));
        else
            System.out.println("Employee Not Found");

        con.close();
    }
    public void updateSalary(int id, double salary) throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary=? WHERE employeeId=?");

        ps.setDouble(1, salary);
        ps.setInt(2, id);

        System.out.println(ps.executeUpdate() > 0 ?
            "Salary Updated Successfully!" : "Employee Not Found");

        con.close();
    }
    public void updateSalary(int id, double percentage, boolean increment)
            throws Exception {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE employees SET salary=salary+(salary*?/100) WHERE employeeId=?");

        ps.setDouble(1, percentage);
        ps.setInt(2, id);

        System.out.println(ps.executeUpdate() > 0 ?
            "Salary Incremented Successfully!" : "Employee Not Found");

        con.close();
    }
    public void displayEmployees() throws Exception {
        Connection con = DBConnection.getConnection();

        ResultSet rs = con.createStatement().executeQuery(
            "SELECT * FROM employees");

        while (rs.next())
            System.out.println(rs.getInt(1) + " " + rs.getString(2) +
                " " + rs.getString(3) + " " + rs.getDouble(4) +
                " " + rs.getString(5));

        con.close();
    }
}