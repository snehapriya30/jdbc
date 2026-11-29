package VehicleRental;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();

        int choice;

        do {
            System.out.println("\n--- Vehicle Rental Management ---");
            System.out.println("1. Add Car");
            System.out.println("2. Add Bike");
            System.out.println("3. Add Truck");
            System.out.println("4. Display Available Vehicles");
            System.out.println("5. Search Vehicle");
            System.out.println("6. Rent Vehicle");
            System.out.println("7. Calculate Rent");
            System.out.println("8. Delete Vehicle");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                case 2:
                case 3:
                    System.out.print("Vehicle ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Vehicle Name: ");
                    String name = sc.nextLine();

                    System.out.print("Rent Per Day: ");
                    double rent = sc.nextDouble();
                    sc.nextLine();

                    Vehicle v;

                    if (choice == 1)
                        v = new Car(id, name, rent, "Available");
                    else if (choice == 2)
                        v = new Bike(id, name, rent, "Available");
                    else
                        v = new Truck(id, name, rent, "Available");

                    dao.addVehicle(v);
                    break;

                case 4:
                    dao.displayAvailableVehicles();
                    break;

                case 5:
                    System.out.print("Enter Vehicle ID: ");
                    Vehicle found = dao.searchVehicle(sc.nextInt());

                    if (found != null) {
                        System.out.println(found.getVehicleName() + " - " + found.getVehicleType());
                    }
                    break;

                case 6:
                    System.out.print("Enter Vehicle ID: ");
                    int rentId = sc.nextInt();
                    Vehicle rented = dao.searchVehicle(rentId);

                    if (rented != null &&
                        rented.getAvailability().equalsIgnoreCase("Available")) {
                        dao.updateAvailability(rentId, "Rented");
                    } else if (rented != null) {
                        System.out.println("Vehicle is already rented!");
                    }
                    break;

                case 7:
                    System.out.print("Enter Vehicle ID: ");
                    Vehicle vehicle = dao.searchVehicle(sc.nextInt());

                    if (vehicle != null) {
                        System.out.print("Enter Rental Days: ");
                        int days = sc.nextInt();

                        if (days > 0) {
                            System.out.println("Total Rent: " +
                                vehicle.calculateRent(days));
                        } else {
                            System.out.println("Enter valid rental days!");
                        }
                    }
                    break;

                case 8:
                    System.out.print("Enter Vehicle ID to Delete: ");
                    dao.deleteVehicle(sc.nextInt());
                    break;

                case 9:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 9);

        sc.close();
    }
}
