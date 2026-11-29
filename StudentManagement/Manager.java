package StudentManagement;
public class Manager extends Employee {

    public Manager(int id, String name, double salary, int deptId) {
        super(id, name, salary, deptId);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }
}
