package StudentManagement;
public class Department {
    private int departmentId;
    private String departmentName;
    public Department(int id, String name) {
        departmentId = id;
        departmentName = name;
    }
    public int getDepartmentId() {
        return departmentId;
    }
    public String getDepartmentName() {
        return departmentName;
    }
}
