package StudentManagement;
public class Developer extends Employee {

    public Developer(int id, String name, double salary, int deptId) {
        super(id, name, salary, deptId);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }
}
