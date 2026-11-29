import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e) throws SQLException {
        String sql = "INSERT INTO employee VALUES(?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.id);
            ps.setString(2, e.name);
            ps.setString(3, e.email);
            ps.setString(4, e.department);
            ps.setDouble(5, e.salary);

            System.out.println(ps.executeUpdate() > 0
                    ? "Employee Added Successfully!"
                    : "Employee Not Added.");
        }
    }
    public void viewEmployees() throws SQLException {
        String sql = "SELECT * FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\nID  Name  Email  Department  Salary");
            while (rs.next()) {
                display(rs);
            }
        }
    }
    public void searchEmployee(int id) throws SQLException {
        String sql = "SELECT * FROM employee WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    display(rs);
                else
                    System.out.println("Employee Not Found!");
            }
        }
    }

    public void updateEmployee(int id, String name,
            String email, String dept) throws SQLException {
        String sql = "UPDATE employee SET emp_name=?, email=?, department=? WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, dept);
            ps.setInt(4, id);

            System.out.println(ps.executeUpdate() > 0
                    ? "Employee Details Updated!"
                    : "Employee Not Found!");
        }
    }

    public void updateSalary(int id, double salary)
            throws SQLException {
        String sql = "UPDATE employee SET salary=? WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() > 0
                    ? "Salary Updated Successfully!"
                    : "Employee Not Found!");
        }
    }

    public void deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM employee WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0
                    ? "Employee Deleted Successfully!"
                    : "Employee Not Found!");
        }
    }

    public void departmentEmployees(String dept)
            throws SQLException {
        String sql = "SELECT * FROM employee WHERE department=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, dept);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    display(rs);
                    found = true;
                }
                if (!found)
                    System.out.println("No Employees in this Department!");
            }
        }
    }
    public void highestPaid() throws SQLException {
        String sql = "SELECT * FROM employee WHERE salary=(" +
                     "SELECT MAX(salary) FROM employee)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next())
                display(rs);
            else
                System.out.println("No Employee Records Found!");
        }
    }

    public void averageSalary() throws SQLException {
        String sql = "SELECT AVG(salary) FROM employee";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            System.out.printf("Average Salary: %.2f%n",
                    rs.getDouble(1));
        }
    }


    private void display(ResultSet rs) throws SQLException {
        System.out.printf("%d  %s  %s  %s  %.2f%n",
                rs.getInt("emp_id"),
                rs.getString("emp_name"),
                rs.getString("email"),
                rs.getString("department"),
                rs.getDouble("salary"));
    }
}
