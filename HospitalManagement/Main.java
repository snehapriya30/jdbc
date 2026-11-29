package HospitalManagement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        int choice;

        do {
            System.out.println("\n--- Hospital Patient Management ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient");
            System.out.println("6. Display Doctor Details");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Doctor Name: ");
                    String doctor = sc.nextLine();

                    System.out.print("Consultation Fee: ");
                    double fee = sc.nextDouble();

                    Patient p = new Patient(
                        id, name, age, disease, doctor, fee
                    );

                    dao.addPatient(p);
                    break;

                case 2:
                    dao.displayPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    dao.searchPatient(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    String newDoctor = sc.nextLine();

                    dao.updateDoctor(pid, newDoctor);
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    dao.deletePatient(sc.nextInt());
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Doctor Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Doctor Age: ");
                    int dage = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Specialization: ");
                    String specialization = sc.nextLine();

                    Doctor d = new Doctor(dname, dage, specialization);
                    d.displayDetails();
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
