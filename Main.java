package BankingSystem;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        try {
            System.out.println("1. Savings Account");
            System.out.println("2. Current Account");
            System.out.print("Choose account type: ");
            int choice = sc.nextInt();

            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();

            sc.nextLine();
            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            BankAccount account;

            if (choice == 1) {
                account = new SavingsAccount(id, name, balance);
                dao.insert(account, "Savings");
            } else {
                account = new CurrentAccount(id, name, balance);
                dao.insert(account, "Current");
            }

            System.out.println("Interest: " + account.calculateInterest());

            System.out.print("\nEnter Account ID to search: ");
            dao.search(sc.nextInt());

            System.out.print("\nEnter Account ID for deposit: ");
            int did = sc.nextInt();

            System.out.print("Enter deposit amount: ");
            dao.deposit(did, sc.nextDouble());

            System.out.print("\nEnter Account ID for withdrawal: ");
            int wid = sc.nextInt();

            System.out.print("Enter withdrawal amount: ");
            dao.withdraw(wid, sc.nextDouble());

            System.out.println("\nFinal Account Details:");
            dao.search(id);

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
