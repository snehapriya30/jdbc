package StudentManagement;
public class Tester extends Employee {

    public Tester(int id, String name, double salary, int deptId) {
        super(id, name, salary, deptId);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}