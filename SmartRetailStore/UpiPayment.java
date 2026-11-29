package SmartRetailStore;
public class UpiPayment extends Payment {

    @Override
    public void processPayment(double amount) {

        System.out.println("UPI payment selected.");

        System.out.println(
            "Amount: Rs." + amount
        );

        System.out.println("Payment successful!");
    }
}