package ESM;
public class Main {
    public static void main(String[] args) {
        try {
            EmployeeDAO dao = new EmployeeDAO();

            Employee e1 = new Employee(
                101, "Priya", "Developer", 30000, "IT");

            Employee e2 = new Employee(
                102, "Arun", "Manager", 45000, "HR");

            dao.insertEmployee(e1);
            dao.insertEmployee(e2);

            System.out.println("\nSearch Employee:");
            dao.searchEmployee(101);
            dao.updateSalary(101, 35000);
            dao.updateSalary(102, 10, true);

            System.out.println("\nUpdated Employee Details:");
            dao.displayEmployees();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}