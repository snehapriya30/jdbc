package SAM;

public class Student {
    private int id, age;
    private String name, department;

    public Student(int id, String name, String department, int age) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }

    public String toString() {
        return id + " " + name + " " + department + " " + age;
    }
}