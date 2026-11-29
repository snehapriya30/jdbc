package SmartRetailStore;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        RetailService service = new RetailService();

        service.loadProducts();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println(" SMART RETAIL STORE MANAGEMENT SYSTEM");
            System.out.println("====================================");

            System.out.println("1. Product Management");
            System.out.println("2. Customer Management");
            System.out.println("3. Shopping Cart");
            System.out.println("4. Generate Bill");
            System.out.println("5. Inventory Management");
            System.out.println("6. Sales History");
            System.out.println("7. Business Reports");
            System.out.println("8. Collections Demonstration");
            System.out.println("0. Exit");

            System.out.print("\nEnter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    int p;

                    do {

                        System.out.println("\nPRODUCT MANAGEMENT");

                        System.out.println("1. Add Product");
                        System.out.println("2. View Products");
                        System.out.println("3. Search Product");
                        System.out.println("4. Update Product");
                        System.out.println("5. Delete Product");
                        System.out.println("6. View Categories");
                        System.out.println("0. Back");

                        System.out.print("Choice: ");

                        p = Integer.parseInt(sc.nextLine());

                        switch (p) {

                            case 1:
                                service.addProduct();
                                break;

                            case 2:
                                service.viewProducts();
                                break;

                            case 3:
                                service.searchProduct();
                                break;

                            case 4:
                                service.updateProduct();
                                break;

                            case 5:
                                service.deleteProduct();
                                break;

                            case 6:
                                service.displayCategories();
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (p != 0);

                    break;

                case 2:

                    int c;

                    do {

                        System.out.println("\nCUSTOMER MANAGEMENT");

                        System.out.println("1. Register Customer");
                        System.out.println("2. View Customers");
                        System.out.println("0. Back");

                        System.out.print("Choice: ");

                        c = Integer.parseInt(sc.nextLine());

                        switch (c) {

                            case 1:
                                service.addCustomer();
                                break;

                            case 2:
                                service.viewCustomers();
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (c != 0);

                    break;

                case 3:

                    int cartChoice;

                    do {

                        System.out.println("\nSHOPPING CART");

                        System.out.println("1. View Products");
                        System.out.println("2. Add Product");
                        System.out.println("3. View Cart");
                        System.out.println("4. Remove Cart Item");
                        System.out.println("0. Back");

                        System.out.print("Choice: ");

                        cartChoice = Integer.parseInt(sc.nextLine());

                        switch (cartChoice) {

                            case 1:
                                service.viewProducts();
                                break;

                            case 2:
                                service.addToCart();
                                break;

                            case 3:
                                service.viewCart();
                                break;

                            case 4:
                                service.removeCartItem();
                                break;

                            case 0:
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (cartChoice != 0);

                    break;

                case 4:

                    service.viewCart();
                    service.checkout();

                    break;

                case 5:

                    System.out.println("\nINVENTORY MANAGEMENT");

                    service.viewProducts();

                    service.lowStock();

                    break;

                case 6:

                    System.out.println(
                        "Sales History is available in MySQL sales table."
                    );

                    service.revenueReport();

                    break;

                case 7:

                    System.out.println("\nBUSINESS REPORTS");

                    service.revenueReport();

                    service.lowStock();

                    break;

                case 8:

                    service.collectionsDemo();

                    break;

                case 0:

                    System.out.println(
                        "Thank you for using Smart Retail Store!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
