package BankingSystem;
public class BankAccount {
    private int accountId;
    private String customerName;
    private double balance;

    public BankAccount(int id, String name, double balance) {
        this.accountId = id;
        this.customerName = name;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double calculateInterest() {
        return 0;
    }

    public void display() {
        System.out.println(accountId + " " + customerName + " " + balance);
    }
}