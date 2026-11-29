package LSM;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        try {
            int choice;

            do {
                System.out.println("\n1.Add Book");
                System.out.println("2.Display Books");
                System.out.println("3.Register Student");
                System.out.println("4.Register Faculty");
                System.out.println("5.Search Book");
                System.out.println("6.Issue Book");
                System.out.println("7.Return Book");
                System.out.println("8.Available Books");
                System.out.println("9.Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID, Name, Author, Copies: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        String name = sc.nextLine();
                        String author = sc.nextLine();
                        int copies = sc.nextInt();

                        dao.addBook(new Book(id, name, author, copies));
                        break;

                    case 2:
                        dao.displayBooks();
                        break;

                    case 3:
                    case 4:
                        System.out.print("Enter Member ID and Name: ");
                        int mid = sc.nextInt();
                        sc.nextLine();
                        String mname = sc.nextLine();

                        Lm member;

                        if (choice == 3) {
                            member = new StudentMember(mid, mname);
                            dao.registerMember(member, "Student");
                        } else {
                            member = new FacultyMember(mid, mname);
                            dao.registerMember(member, "Faculty");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Book ID: ");
                        dao.searchBook(sc.nextInt());
                        break;

                    case 6:
                        System.out.print("Enter Book ID to issue: ");
                        dao.updateCopies(sc.nextInt(), -1);
                        break;

                    case 7:
                        System.out.print("Enter Book ID to return: ");
                        dao.updateCopies(sc.nextInt(), 1);
                        break;

                    case 8:
                        dao.availableBooks();
                        break;

                    case 9:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 9);

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
