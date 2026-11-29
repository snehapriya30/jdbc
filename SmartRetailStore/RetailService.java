package SmartRetailStore;
import java.sql.*;
import java.util.*;

public class RetailService {

    Scanner sc = new Scanner(System.in);

    ArrayList<Product> products = new ArrayList<>();

    HashMap<Integer, Product> productMap = new HashMap<>();

    HashSet<String> categories = new HashSet<>();

    LinkedList<CartItem> cart = new LinkedList<>();

    LinkedHashSet<Integer> recentlyViewed = new LinkedHashSet<>();

    TreeSet<Double> prices = new TreeSet<>();

    TreeMap<Integer, Integer> stockMap = new TreeMap<>();

    public void loadProducts() {

        products.clear();
        productMap.clear();
        categories.clear();
        prices.clear();
        stockMap.clear();

        String query = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();Statement st = con.createStatement();ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"),
                    rs.getString("supplier")
                );

                products.add(p);

                productMap.put(p.getProductId(), p);

                categories.add(p.getCategory());

                prices.add(p.getPrice());

                stockMap.put(
                    p.getProductId(),
                    p.getStockQuantity()
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void addProduct() {

        try {

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            System.out.print("Category: ");
            String category = sc.nextLine();

            System.out.print("Price: ");
            double price = Double.parseDouble(sc.nextLine());

            System.out.print("Stock: ");
            int stock = Integer.parseInt(sc.nextLine());

            System.out.print("Supplier: ");
            String supplier = sc.nextLine();

            if (price <= 0 || stock < 0) {
                System.out.println("Invalid price or stock.");
                return;
            }

            String query =
                "INSERT INTO products " +
                "(product_name,category,price,stock_quantity,supplier) " +
                "VALUES(?,?,?,?,?)";

            try (Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, name);
                ps.setString(2, category);
                ps.setDouble(3, price);
                ps.setInt(4, stock);
                ps.setString(5, supplier);

                ps.executeUpdate();

                System.out.println("Product added successfully!");
            }

            loadProducts();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void viewProducts() {

        loadProducts();

        System.out.println("\nPRODUCT DETAILS");

        for (Product p : products) {
            System.out.println(p);
        }
    }
    public void searchProduct() {

        System.out.print("Enter Product ID: ");

        int id = Integer.parseInt(sc.nextLine());

        loadProducts();

        Product p = productMap.get(id);

        if (p != null) {

            System.out.println(p);

            recentlyViewed.add(id);

        } else {

            System.out.println("Product not found!");
        }
    }
    public void updateProduct() {

        try {

            System.out.print("Enter Product ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Price: ");
            double price = Double.parseDouble(sc.nextLine());

            if (price <= 0) {
                System.out.println("Price must be positive.");
                return;
            }

            String query =
                "UPDATE products SET price=? WHERE product_id=?";

            try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)) {

                ps.setDouble(1, price);
                ps.setInt(2, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product updated!");
                } else {
                    System.out.println("Product not found!");
                }
            }

            loadProducts();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void deleteProduct() {

        try {

            System.out.print("Enter Product ID: ");

            int id = Integer.parseInt(sc.nextLine());

            String query =
                "DELETE FROM products WHERE product_id=?";

            try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Product deleted!");
                } else {
                    System.out.println("Product not found!");
                }
            }

            loadProducts();

        } catch (SQLException e) {

            System.out.println(
                "Cannot delete product if sales records refer to it."
            );
        }
    }

    
    public void displayCategories() {

        loadProducts();

        System.out.println("Available Categories:");

        for (String category : categories) {
            System.out.println(category);
        }
    }

    public void addCustomer() {

        try {

            System.out.print("Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("City: ");
            String city = sc.nextLine();

            String query =
                "INSERT INTO customers " +
                "(customer_name,phone,email,city) VALUES(?,?,?,?)";

            try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(query)) {

                ps.setString(1, name);
                ps.setString(2, phone);
                ps.setString(3, email);
                ps.setString(4, city);

                ps.executeUpdate();

                System.out.println("Customer registered!");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void viewCustomers() {

        String query = "SELECT * FROM customers";

        try (Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {

                System.out.println(
                    rs.getInt("customer_id") + " | " +
                    rs.getString("customer_name") + " | " +
                    rs.getString("phone") + " | " +
                    rs.getString("city")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void addToCart() {

        try {

            loadProducts();

            viewProducts();

            System.out.print("Enter Product ID: ");
            int id = Integer.parseInt(sc.nextLine());

            Product p = productMap.get(id);

            if (p == null) {
                System.out.println("Product not found!");
                return;
            }

            System.out.print("Enter Quantity: ");
            int quantity = Integer.parseInt(sc.nextLine());

            if (quantity <= 0 || quantity > p.getStockQuantity()) {
                System.out.println("Invalid quantity or insufficient stock!");
                return;
            }

            CartItem existing = null;

            for (CartItem item : cart) {

                if (item.getProduct().getProductId() == id) {
                    existing = item;
                    break;
                }
            }

            if (existing != null) {

                if (existing.getQuantity() + quantity >
                    p.getStockQuantity()) {

                    System.out.println("Insufficient stock!");
                    return;
                }

                existing.setQuantity(
                    existing.getQuantity() + quantity
                );

            } else {

                cart.add(new CartItem(p, quantity));
            }

            System.out.println("Product added to cart!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void viewCart() {

        double total = 0;

        System.out.println("\nSHOPPING CART");

        for (CartItem item : cart) {

            double subtotal = item.getSubtotal();

            System.out.println(
                item.getProduct().getProductName() +
                " | Quantity: " + item.getQuantity() +
                " | Subtotal: Rs." + subtotal
            );

            total += subtotal;
        }

        System.out.println("---------------------------");

        System.out.println("Total Amount: Rs." + total);
    }
    public void removeCartItem() {

        System.out.print("Enter Product ID: ");

        int id = Integer.parseInt(sc.nextLine());

        boolean removed = cart.removeIf(
            item -> item.getProduct().getProductId() == id
        );

        if (removed) {
            System.out.println("Item removed!");
        } else {
            System.out.println("Item not found!");
        }
    }
    public void checkout() {

        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        try {

            System.out.print("Enter Customer ID: ");

            int customerId = Integer.parseInt(sc.nextLine());

            try (Connection con = DBConnection.getConnection()) {

                con.setAutoCommit(false);

                try {
                    try (PreparedStatement ps = con.prepareStatement(
                        "SELECT customer_id FROM customers WHERE customer_id=?")) {

                        ps.setInt(1, customerId);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (!rs.next()) {
                                throw new SQLException("Customer not found!");
                            }
                        }
                    }

                    double total = 0;

                    for (CartItem item : cart) {
                        total += item.getSubtotal();
                    }

                    System.out.println("\nPAYMENT MODE");
                    System.out.println("1. Cash");
                    System.out.println("2. UPI");
                    System.out.println("3. Card");

                    System.out.print("Choose: ");

                    int choice = Integer.parseInt(sc.nextLine());

                    Payment payment;
                    String mode;

                    switch (choice) {

                        case 1:
                            payment = new CashPayment();
                            mode = "Cash";
                            break;

                        case 2:
                            payment = new UpiPayment();
                            mode = "UPI";
                            break;

                        case 3:
                            payment = new CardPayment();
                            mode = "Card";
                            break;

                        default:
                            throw new IllegalArgumentException(
                                "Invalid payment mode"
                            );
                    }
                    payment.processPayment(total);
                    String saleQuery =
                        "INSERT INTO sales " +
                        "(customer_id,total_amount,payment_mode) " +
                        "VALUES(?,?,?)";

                    int saleId;

                    try (PreparedStatement ps = con.prepareStatement(
                        saleQuery, Statement.RETURN_GENERATED_KEYS)) {

                        ps.setInt(1, customerId);
                        ps.setDouble(2, total);
                        ps.setString(3, mode);

                        ps.executeUpdate();

                        try (ResultSet rs = ps.getGeneratedKeys()) {

                            if (!rs.next()) {
                                throw new SQLException("Sale ID not generated");
                            }

                            saleId = rs.getInt(1);
                        }
                    }
                    for (CartItem item : cart) {

                        int productId =
                            item.getProduct().getProductId();

                        int quantity = item.getQuantity();

                        double price =
                            item.getProduct().getPrice();

                        double subtotal =
                            item.getSubtotal();
                        try (PreparedStatement ps = con.prepareStatement(
                            "SELECT stock_quantity FROM products " +
                            "WHERE product_id=? FOR UPDATE")) {

                            ps.setInt(1, productId);

                            try (ResultSet rs = ps.executeQuery()) {

                                if (!rs.next() ||
                                    rs.getInt(1) < quantity) {

                                    throw new SQLException(
                                        "Insufficient stock for " +
                                        item.getProduct().getProductName()
                                    );
                                }
                            }
                        }

                        try (PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO sale_items " +
                            "(sale_id,product_id,quantity,price,subtotal) " +
                            "VALUES(?,?,?,?,?)")) {

                            ps.setInt(1, saleId);
                            ps.setInt(2, productId);
                            ps.setInt(3, quantity);
                            ps.setDouble(4, price);
                            ps.setDouble(5, subtotal);

                            ps.executeUpdate();
                        }
                        try (PreparedStatement ps = con.prepareStatement(
                            "UPDATE products SET stock_quantity = " +
                            "stock_quantity - ? WHERE product_id=? " +
                            "AND stock_quantity >= ?")) {

                            ps.setInt(1, quantity);
                            ps.setInt(2, productId);
                            ps.setInt(3, quantity);

                            if (ps.executeUpdate() == 0) {
                                throw new SQLException("Stock update failed");
                            }
                        }
                        try (PreparedStatement ps = con.prepareStatement(
                            "INSERT INTO stock_history " +
                            "(product_id,change_type,quantity) " +
                            "VALUES(?,'SALE',?)")) {

                            ps.setInt(1, productId);
                            ps.setInt(2, quantity);

                            ps.executeUpdate();
                        }
                    }
                    con.commit();

                    System.out.println("\n========== BILL ==========");
                    System.out.println("Sale ID: " + saleId);

                    for (CartItem item : cart) {
                        System.out.println(
                            item.getProduct().getProductName() +
                            " x " + item.getQuantity() +
                            " = Rs." + item.getSubtotal()
                        );
                    }

                    System.out.println("Total: Rs." + total);
                    System.out.println("Payment: " + mode);
                    System.out.println("==========================");

                    cart.clear();

                    loadProducts();

                } catch (Exception e) {

                    con.rollback();

                    System.out.println(
                        "Checkout failed. Transaction rolled back: " +
                        e.getMessage()
                    );
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void lowStock() {

        loadProducts();

        System.out.println("\nLOW STOCK PRODUCTS");

        for (Product p : products) {

            if (p.getStockQuantity() < 10) {
                System.out.println(p);
            }
        }
    }
    public void revenueReport() {

        String query =
            "SELECT SUM(total_amount), COUNT(*), AVG(total_amount) " +
            "FROM sales";

        try (Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query)) {

            if (rs.next()) {

                System.out.println(
                    "Total Revenue: Rs." + rs.getDouble(1)
                );

                System.out.println(
                    "Total Sales: " + rs.getInt(2)
                );

                System.out.println(
                    "Average Sale: Rs." + rs.getDouble(3)
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void collectionsDemo() {

        loadProducts();

        System.out.println("\nARRAYLIST");
        System.out.println(products);

        System.out.println("\nHASHMAP");
        System.out.println(productMap);

        System.out.println("\nHASHSET - CATEGORIES");
        System.out.println(categories);

        System.out.println("\nTREESET - SORTED PRICES");
        System.out.println(prices);

        System.out.println("\nLINKEDHASHSET - RECENTLY VIEWED");
        System.out.println(recentlyViewed);

        System.out.println("\nTREEMAP - STOCK");
        System.out.println(stockMap);
    }
}