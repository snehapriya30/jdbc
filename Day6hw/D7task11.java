public class D7task11 {
    private int studentId, age;
    private String studentName, department;
    private double marks;

    public Student(int studentId, String studentName, String department, int age, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getDepartment() { return department; }
    public int getAge() { return age; }
    public double getMarks() { return marks; }

    public void setMarks(double marks) { this.marks = marks; }

    public String toString() {
        return studentId + " | " + studentName + " | " +
               department + " | " + age + " | " + marks;
    }
}