package ProductIneven;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        try {
            int choice;

            do {
                System.out.println("\n1.Add Product");
                System.out.println("2.View Products");
                System.out.println("3.Search Product");
                System.out.println("4.Update Product");
                System.out.println("5.Delete Product");
                System.out.println("6.Low Stock Products");
                System.out.println("7.Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter ID, Name, Category, Price, Stock: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        String name = sc.nextLine();
                        String category = sc.nextLine();
                        double price = sc.nextDouble();
                        int stock = sc.nextInt();

                        dao.addProduct(new Product(id, name, category, price, stock));
                        break;

                    case 2:
                        dao.viewProducts();
                        break;

                    case 3:
                        System.out.print("Enter Product ID: ");
                        dao.searchProduct(sc.nextInt());
                        break;

                    case 4:
                        System.out.print("Enter ID, New Price and Stock: ");
                        dao.updateProduct(sc.nextInt(), sc.nextDouble(), sc.nextInt());
                        break;

                    case 5:
                        System.out.print("Enter Product ID: ");
                        dao.deleteProduct(sc.nextInt());
                        break;

                    case 6:
                        dao.lowStock();
                        break;

                    case 7:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 7);

        } catch (Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
