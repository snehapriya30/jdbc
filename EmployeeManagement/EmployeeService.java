import java.sql.SQLException;

public class EmployeeService {
    EmployeeDAO dao = new EmployeeDAO();

    public void add(Employee e) throws SQLException {
        dao.addEmployee(e);
    }

    public void view() throws SQLException {
        dao.viewEmployees();
    }

    public void search(int id) throws SQLException {
        dao.searchEmployee(id);
    }

    public void update(int id, String name,
            String email, String dept) throws SQLException {
        dao.updateEmployee(id, name, email, dept);
    }

    public void salary(int id, double amount)
            throws SQLException {
        dao.updateSalary(id, amount);
    }

    public void delete(int id) throws SQLException {
        dao.deleteEmployee(id);
    }

    public void department(String dept) throws SQLException {
        dao.departmentEmployees(dept);
    }

    public void highest() throws SQLException {
        dao.highestPaid();
    }

    public void average() throws SQLException {
        dao.averageSalary();
    }
}
