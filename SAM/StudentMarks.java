package SAM;

public class StudentMarks {
    private int markId, studentId, marks;
    private String subject;

    public StudentMarks(int markId, int studentId, String subject, int marks) {
        this.markId = markId;
        this.studentId = studentId;
        this.subject = subject;
        this.marks = marks;
    }

    public int getMarkId() { return markId; }
    public int getStudentId() { return studentId; }
    public int getMarks() { return marks; }

    public void setMarks(int marks) { this.marks = marks; }

    public String toString() {
        return studentId + " " + subject + " " + marks;
    }
}