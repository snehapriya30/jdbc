package set3;
abstract class Product {
    int productId;
    String productName;
    double price;
    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }
    abstract double calculateDiscount();
}
class Electronics extends Product {
    Electronics(int productId, String productName, double price) {
        super(productId, productName, price);
    }
    @Override
    double calculateDiscount() {
        return price * 0.10;
    }
}
public class Main {
    public static void main(String[] args) {
        Electronics e = new Electronics(201, "Laptop", 45000);
        double discount = e.calculateDiscount();
        double finalPrice = e.price - discount;
        System.out.println("Product ID: " + e.productId);
        System.out.println("Product Name: " + e.productName);
        System.out.println("Original Price: " + e.price);
        System.out.println("Discount Amount: " + discount);
        System.out.println("Final Price: " + finalPrice);
    }
}
