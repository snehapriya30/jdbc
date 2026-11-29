package StudentExam;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        Resultoperations dao = new ResultDAO();

        int choice;

        do {
            System.out.println("\n--- Student Examination Management ---");
            System.out.println("1. Insert Result");
            System.out.println("2. Retrieve Result");
            System.out.println("3. Update Marks");
            System.out.println("4. Display Students Above 80");
            System.out.println("5. Average Marks");
            System.out.println("6. Highest Marks");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Result ID: ");
                    int rid = sc.nextInt();

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Marks: ");
                    int marks = sc.nextInt();

                    StudentResult s = new StudentResult(
                        rid, sid, name, subject, marks
                    );

                    dao.insertResult(s);
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    dao.retrieveResult(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Result ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = sc.nextInt();

                    dao.updateMarks(id, newMarks);
                    break;

                case 4:
                    ((ResultDAO) dao).displayAbove80();
                    break;

                case 5:
                    ((ResultDAO) dao).averageMarks();
                    break;

                case 6:
                    ((ResultDAO) dao).highestMarks();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
