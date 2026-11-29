package SmartRetailStore;
public class CashPayment extends Payment {

    @Override
    public void processPayment(double amount) {

        System.out.println("Cash payment selected.");

        System.out.println(
            "Amount: Rs." + amount
        );

        System.out.println("Payment successful!");
    }
}
