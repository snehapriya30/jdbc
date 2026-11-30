package set1;
class Student1 {
    int studentId;
    String studentName;
    Student1(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
    }
}
class ScholarshipStudent extends Student1 {
    double scholarshipAmount;
    ScholarshipStudent(int studentId, String studentName,double scholarshipAmount) {
        super(studentId, studentName);
        this.scholarshipAmount = scholarshipAmount;
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Scholarship Amount: " + scholarshipAmount);
    }
}
    public static void main(String[] args) {
        ScholarshipStudent s = new ScholarshipStudent(101, "Ravi", 5000);

        s.displayDetails();
    }