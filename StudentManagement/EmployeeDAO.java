package StudentManagement;
import java.sql.*;
public class EmployeeDAO {
    Connection con;
    public EmployeeDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/employee_db",
            "root", "sneha955"
        );
    }
    public void addEmployee(Employee e) throws Exception {
        String sql = "INSERT INTO employees VALUES(?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, e.getEmployeeId());
        ps.setString(2, e.getEmployeeName());
        ps.setDouble(3, e.getSalary());
        ps.setInt(4, e.getDepartmentId());

        ps.executeUpdate();
        System.out.println("Employee Added Successfully!");
    }
    public void displayEmployees() throws Exception {
        String sql = "SELECT * FROM employees ORDER BY departmentId";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getInt("employeeId") + " " +
                rs.getString("employeeName") + " " +
                rs.getDouble("salary") + " " +
                rs.getInt("departmentId")
            );
        }
    }
    public Employee searchEmployee(int id) throws Exception {
        String sql = "SELECT * FROM employees WHERE employeeId=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            int deptId = rs.getInt("departmentId");
            String name = rs.getString("employeeName");
            double salary = rs.getDouble("salary");

            return new Employee(id, name, salary, deptId);
        }

        System.out.println("Employee Not Found!");
        return null;
    }

    public void displayEmployeeDepartments() throws Exception {
        String sql = "SELECT e.employeeName, d.departmentName " + "FROM employees e JOIN departments d " +"ON e.departmentId = d.departmentId";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getString("employeeName") + " - " +
                rs.getString("departmentName")
            );
        }
    }
}
