package SMS;
public class Main {
    public static void main(String[] args) {
        try {
            StudentDAO dao = new StudentDAO();

            Student s1 = new Student(
                101, "Priya", 20, "CSE", "priya@gmail.com");

            Student s2 = new Student(
                102, "Arun", 21, "ECE", "arun@gmail.com");

            dao.insertStudent(s1);
            dao.insertStudent(s2);

            System.out.println("\nStudent Details:");
            dao.displayStudents();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
