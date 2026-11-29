public class Employee {
    private int employeeId;
    private String employeeName, department;
    private double salary;

    public Employee(int employeeId, String employeeName,
                    String department, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.salary = salary;
    }

    public int getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return employeeId + " | " + employeeName + " | " +
               department + " | " + salary;
    }
}