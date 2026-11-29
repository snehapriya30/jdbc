package ESM;
public class Employee {
    private int employeeId;
    private String employeeName, designation, department;
    private double salary;
    public Employee(int id, String name, String designation,
                    double salary, String department) {
        this.employeeId = id;
        this.employeeName = name;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
    }
    public int getEmployeeId() { return employeeId; }
    public String getEmployeeName() { return employeeName; }
    public String getDesignation() { return designation; }
    public double getSalary() { return salary; }
    public String getDepartment() { return department; }
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
