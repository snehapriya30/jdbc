package ProductIneven;
public interface ProductOperations {
    void addProduct(Product p) throws Exception;
    void viewProducts() throws Exception;
    void searchProduct(int id) throws Exception;
    void updateProduct(int id, double price, int stock) throws Exception;
    void deleteProduct(int id) throws Exception;
}
