package StudentManagement;
public class Employee {
    private int employeeId;
    private String employeeName;
    private double salary;
    private int departmentId;

    public Employee(int id, String name, double salary, int deptId) {
        this.employeeId = id;
        this.employeeName = name;
        this.salary = salary;
        this.departmentId = deptId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public double calculateBonus() {
        return salary * 0.05;
    }

    public void displayDetails() {
        System.out.println(employeeId + " " + employeeName + " " + salary);
    }
}
