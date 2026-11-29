import java.util.Scanner;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        while (true) {
            try {
                System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
                System.out.println("1. Add Employee");
                System.out.println("2. View All Employees");
                System.out.println("3. Search Employee");
                System.out.println("4. Update Employee Details");
                System.out.println("5. Update Employee Salary");
                System.out.println("6. Delete Employee");
                System.out.println("7. Display Employees by Department");
                System.out.println("8. Display Highest Paid Employee");
                System.out.println("9. Display Average Salary");
                System.out.println("10. Exit");
                System.out.print("Enter Your Choice: ");

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Employee ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Department: ");
                        String dept = sc.nextLine();
                        System.out.print("Salary: ");
                        double salary = Double.parseDouble(sc.nextLine());

                        if (id <= 0 || salary < 0 ||
                            name.isBlank() || email.isBlank() ||
                            dept.isBlank()) {
                            System.out.println("Enter valid employee details!");
                            break;
                        }

                        service.add(new Employee(
                            id, name, email, dept, salary));
                        break;

                    case 2:
                        service.view();
                        break;

                    case 3:
                        System.out.print("Enter Employee ID: ");
                        service.search(Integer.parseInt(sc.nextLine()));
                        break;

                    case 4:
                        System.out.print("Enter Employee ID: ");
                        id = Integer.parseInt(sc.nextLine());
                        System.out.print("New Name: ");
                        name = sc.nextLine();
                        System.out.print("New Email: ");
                        email = sc.nextLine();
                        System.out.print("New Department: ");
                        dept = sc.nextLine();

                        if (name.isBlank() || email.isBlank() ||
                            dept.isBlank()) {
                            System.out.println("Fields cannot be empty!");
                            break;
                        }
                        service.update(id, name, email, dept);
                        break;

                    case 5:
                        System.out.print("Enter Employee ID: ");
                        id = Integer.parseInt(sc.nextLine());
                        System.out.print("Enter New Salary: ");
                        salary = Double.parseDouble(sc.nextLine());
                        if (salary < 0) {
                            System.out.println("Invalid Salary!");
                            break;
                        }
                        service.salary(id, salary);
                        break;

                    case 6:
                        System.out.print("Enter Employee ID: ");
                        service.delete(Integer.parseInt(sc.nextLine()));
                        break;

                    case 7:
                        System.out.print("Enter Department: ");
                        service.department(sc.nextLine());
                        break;

                    case 8:
                        service.highest();
                        break;

                    case 9:
                        service.average();
                        break;

                    case 10:
                        System.out.println("Thank You!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice! Try Again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid Input! Enter the correct number.");
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }
}
