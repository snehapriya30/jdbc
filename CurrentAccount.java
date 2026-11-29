package BankingSystem;
public class CurrentAccount extends BankAccount {

    public CurrentAccount(int id, String name, double balance) {
        super(id, name, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * 0.02;
    }
}