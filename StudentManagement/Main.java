package StudentManagement;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        int choice;

        do {
            System.out.println("\n--- Employee Department Management ---");
            System.out.println("1. Add Developer");
            System.out.println("2. Add Tester");
            System.out.println("3. Add Manager");
            System.out.println("4. Display Employees");
            System.out.println("5. Search Employee");
            System.out.println("6. Display Employee and Department");
            System.out.println("7. Calculate Bonus");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                case 2:
                case 3:
                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Salary: ");
                    double salary = sc.nextDouble();

                    System.out.print("Department ID: ");
                    int deptId = sc.nextInt();

                    Employee e;

                    if (choice == 1)
                        e = new Developer(id, name, salary, deptId);
                    else if (choice == 2)
                        e = new Tester(id, name, salary, deptId);
                    else
                        e = new Manager(id, name, salary, deptId);

                    dao.addEmployee(e);
                    break;

                case 4:
                    dao.displayEmployees();
                    break;

                case 5:
                    System.out.print("Enter Employee ID: ");
                    Employee emp = dao.searchEmployee(sc.nextInt());

                    if (emp != null)
                        emp.displayDetails();
                    break;

                case 6:
                    dao.displayEmployeeDepartments();
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    Employee bonusEmp = dao.searchEmployee(sc.nextInt());

                    if (bonusEmp != null) {
                        System.out.println(
                            "Bonus: " + bonusEmp.calculateBonus()
                        );
                    }
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
