package SmartRetailStore;

interface Payment {
    void processPayment(double amount);
}

class CashPayment implements Payment {
    public void processPayment(double amount) {
        System.out.println("Cash payment: Rs." + amount);
        System.out.println("Payment successful!");
    }
}

class UpiPayment implements Payment {
    public void processPayment(double amount) {
        System.out.println("UPI payment: Rs." + amount);
        System.out.println("Payment successful!");
    }
}

class CardPayment implements Payment {
    public void processPayment(double amount) {
        System.out.println("Card payment: Rs." + amount);
        System.out.println("Payment successful!");
    }
}
