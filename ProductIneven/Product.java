package ProductIneven;
public class Product {
    private int productId, stockQuantity;
    private String productName, category;
    private double price;

    public Product(int id, String name, String category, double price, int stock) {
        this.productId = id;
        this.productName = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stock;
    }

    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }

    public String toString() {
        return productId + " " + productName + " " + category + " " + price + " " + stockQuantity;
    }
}
