package SmartRetailStore;
public class Product {

    private int productId;
    private String productName;
    private String category;
    private double price;
    private int stockQuantity;
    private String supplier;

    public Product(int productId, String productName,String category, double price,int stockQuantity, String supplier) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
        this.supplier = supplier;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setStockQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Stock cannot be negative"
            );
        }
        stockQuantity = quantity;
    }

    public String toString() {
        return productId + " | " +productName + " | " +category + " | Rs." +price + " | Stock: " +stockQuantity;
    }
}