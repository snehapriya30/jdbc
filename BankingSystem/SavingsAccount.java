package BankingSystem;
public class SavingsAccount extends BankAccount {

    public SavingsAccount(int id, String name, double balance) {
        super(id, name, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.05;
    }
}