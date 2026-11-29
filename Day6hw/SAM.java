package Day6hw;
import java.sql.*;
import java.util.*;
public class SAM {
    static class Student {
        private int id, age;
        private String name, department;

        Student(int id, String name, String department, int age) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.age = age;
        }

        int getId() { return id; }
        String getDepartment() { return department; }

        public String toString() {
            return id + " " + name + " " + department + " " + age;
        }
    }

    // StudentMarks class
    static class StudentMarks {
        int markId, studentId, marks;
        String subject;

        StudentMarks(int markId, int studentId, String subject, int marks) {
            this.markId = markId;
            this.studentId = studentId;
            this.subject = subject;
            this.marks = marks;
        }

        public String toString() {
            return studentId + " " + subject + " " + marks;
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<StudentMarks> records = new ArrayList<>();
        HashSet<String> departments = new HashSet<>();
        HashMap<Integer, String> studentMap = new HashMap<>();
        TreeSet<Integer> uniqueMarks = new TreeSet<>();
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student_db", "root", "root")) {

            // 1. Retrieve students
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM students");

            while (rs.next()) {
                Student s = new Student(rs.getInt("student_id"),
                        rs.getString("student_name"),
                        rs.getString("department"),
                        rs.getInt("age"));

                students.add(s);
                departments.add(s.getDepartment());
                studentMap.put(s.getId(), rs.getString("student_name"));
            }

            // 2. Retrieve marks
            rs = con.createStatement().executeQuery("SELECT * FROM marks");

            while (rs.next()) {
                StudentMarks m = new StudentMarks(
                        rs.getInt("mark_id"), rs.getInt("student_id"),
                        rs.getString("subject"), rs.getInt("marks"));

                records.add(m);
                uniqueMarks.add(m.marks);
            }

            // 3. Display all students
            System.out.println("\nAll Students:");
            students.forEach(System.out::println);

            // 4. Search student using HashMap
            System.out.print("\nEnter student ID to search: ");
            int id = sc.nextInt();
            System.out.println(studentMap.getOrDefault(id, "Student Not Found"));

            // 5. Display departments
            System.out.println("\nUnique Departments: " + departments);

            // 6. Display sorted unique marks
            System.out.println("Unique Marks: " + uniqueMarks);

            // 7. Calculate average marks
            double total = 0;
            for (StudentMarks m : records)
                total += m.marks;

            double average = records.isEmpty() ? 0 : total / records.size();
            System.out.println("Average Marks: " + average);

            // 8. Display marks above 80
            System.out.println("\nStudents Scoring Above 80:");
            for (StudentMarks m : records)
                if (m.marks > 80)
                    System.out.println(studentMap.get(m.studentId) + " " + m);

            // 9. Insert a new student
            System.out.print("\nEnter new student ID, name, department and age: ");
            int newId = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            String dept = sc.nextLine();
            int age = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO students VALUES(?,?,?,?)");
            ps.setInt(1, newId);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setInt(4, age);
            ps.executeUpdate();

            Student s = new Student(newId, name, dept, age);
            students.add(s);
            departments.add(dept);
            studentMap.put(newId, name);
            System.out.println("Student Inserted!");

            // 10. Update student marks
            System.out.print("\nEnter mark ID and new marks: ");
            int mid = sc.nextInt();
            int newMarks = sc.nextInt();

            ps = con.prepareStatement(
                    "UPDATE marks SET marks=? WHERE mark_id=?");
            ps.setInt(1, newMarks);
            ps.setInt(2, mid);

            if (ps.executeUpdate() > 0) {
                for (StudentMarks m : records)
                    if (m.markId == mid)
                        m.marks = newMarks;

                uniqueMarks.clear();
                for (StudentMarks m : records)
                    uniqueMarks.add(m.marks);

                System.out.println("Marks Updated!");
            }

            // 11. Delete student
            System.out.print("\nEnter student ID to delete: ");
            int did = sc.nextInt();

            ps = con.prepareStatement(
                    "DELETE FROM students WHERE student_id=?");
            ps.setInt(1, did);

            if (ps.executeUpdate() > 0) {
                students.removeIf(st -> st.getId() == did);
                studentMap.remove(did);
                records.removeIf(m -> m.studentId == did);

                departments.clear();
                for (Student st : students)
                    departments.add(st.getDepartment());

                uniqueMarks.clear();
                for (StudentMarks m : records)
                    uniqueMarks.add(m.marks);

                System.out.println("Student Deleted!");
            }

            // 12. Final academic report
            System.out.println("\n===== FINAL ACADEMIC REPORT =====");

            System.out.println("\nAll Students:");
            students.forEach(System.out::println);

            System.out.println("\nStudent ID and Name: " + studentMap);
            System.out.println("Departments: " + departments);
            System.out.println("Unique Sorted Marks: " + uniqueMarks);

            System.out.println("\nAll Marks:");
            records.forEach(System.out::println);

            total = 0;
            for (StudentMarks m : records)
                total += m.marks;

            average = records.isEmpty() ? 0 : total / records.size();
            System.out.println("Average Marks: " + average);

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
