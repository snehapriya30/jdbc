package SmartRetailStore;
public class CardPayment extends Payment {

    @Override
    public void processPayment(double amount) {

        System.out.println("Card payment selected.");

        System.out.println(
            "Amount: Rs." + amount
        );

        System.out.println("Payment successful!");
    }
}
