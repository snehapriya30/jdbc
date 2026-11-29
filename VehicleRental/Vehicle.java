package VehicleRental;
public abstract class Vehicle {
    private int vehicleId;
    private String vehicleName;
    private String vehicleType;
    private double rentPerDay;
    private String availability;

    public Vehicle(int id, String name, String type,double rent, String availability) {
        this.vehicleId = id;
        this.vehicleName = name;
        this.vehicleType = type;
        this.rentPerDay = rent;
        this.availability = availability;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getVehicleName() {
        return vehicleName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public String getAvailability() {
        return availability;
    }

    public abstract double calculateRent(int days);
}