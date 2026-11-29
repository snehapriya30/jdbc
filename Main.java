package SAM;

import java.util.*;
import SAM.*;
import SAM.StudentDAO;

public class Main {
    public static void main(String[] args) {
        try {
            StudentDAO dao = new StudentDAO();

            ArrayList<Student> students = dao.getStudents();
            ArrayList<StudentMarks> records = dao.getMarks();

            HashSet<String> departments = new HashSet<>();
            HashMap<Integer, String> studentMap = new HashMap<>();
            TreeSet<Integer> uniqueMarks = new TreeSet<>();

            for (Student s : students) {
                departments.add(s.getDepartment());
                studentMap.put(s.getId(), s.getName());
            }

            for (StudentMarks m : records)
                uniqueMarks.add(m.getMarks());

            System.out.println("All Students:");
            students.forEach(System.out::println);

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter student ID to search: ");
            int id = sc.nextInt();
            System.out.println(studentMap.getOrDefault(id, "Student Not Found"));

            System.out.println("\nDepartments: " + departments);
            System.out.println("Unique Marks: " + uniqueMarks);

            double total = 0;
            System.out.println("\nStudents Scoring Above 80:");

            for (StudentMarks m : records) {
                total += m.getMarks();
                if (m.getMarks() > 80)
                    System.out.println(studentMap.get(m.getStudentId()) + " " + m);
            }

            System.out.println("Average Marks: " +
                    (records.isEmpty() ? 0 : total / records.size()));
            System.out.print("\nEnter new student ID, name and department: ");
            int newId = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            String dept = sc.nextLine();

            Student s = new Student(newId, name, dept, 20);
            dao.insertStudent(s);

            students.add(s);
            departments.add(dept);
            studentMap.put(newId, name);
            System.out.println("Student Inserted!");
            System.out.print("\nEnter mark ID and new marks: ");
            int mid = sc.nextInt();
            int newMarks = sc.nextInt();

            dao.updateMarks(mid, newMarks);

            for (StudentMarks m : records)
                if (m.getMarkId() == mid)
                    m.setMarks(newMarks);

            uniqueMarks.clear();
            for (StudentMarks m : records)
                uniqueMarks.add(m.getMarks());

            System.out.println("Marks Updated!");
            System.out.print("\nEnter student ID to delete: ");
            int did = sc.nextInt();

            dao.deleteStudent(did);

            students.removeIf(st -> st.getId() == did);
            studentMap.remove(did);
            records.removeIf(m -> m.getStudentId() == did);

            departments.clear();
            for (Student st : students)
                departments.add(st.getDepartment());

            uniqueMarks.clear();
            for (StudentMarks m : records)
                uniqueMarks.add(m.getMarks());

            System.out.println("Student Deleted!");
            System.out.println("\n===== FINAL ACADEMIC REPORT =====");

            System.out.println("\nStudents:");
            students.forEach(System.out::println);

            System.out.println("\nStudent Map: " + studentMap);
            System.out.println("Departments: " + departments);
            System.out.println("Unique Marks: " + uniqueMarks);

            System.out.println("\nMarks Records:");
            records.forEach(System.out::println);

            total = 0;
            for (StudentMarks m : records)
                total += m.getMarks();

            System.out.println("Average Marks: " +
                    (records.isEmpty() ? 0 : total / records.size()));

            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}