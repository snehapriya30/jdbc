package VehicleRental;
import java.sql.*;

public class VehicleDAO {

    Connection con;

    public VehicleDAO() throws SQLException {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/vehicle_db",
            "root", "sneha955"
        );
    }
    public void addVehicle(Vehicle v) throws SQLException {
        String sql = "INSERT INTO vehicles VALUES(?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, v.getVehicleId());
        ps.setString(2, v.getVehicleName());
        ps.setString(3, v.getVehicleType());
        ps.setDouble(4, v.getRentPerDay());
        ps.setString(5, v.getAvailability());

        ps.executeUpdate();
        System.out.println("Vehicle Added Successfully!");
    }
    public void displayAvailableVehicles() throws SQLException {
        String sql = "SELECT * FROM vehicles WHERE availability='Available'";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                rs.getInt("vehicleId") + " " +
                rs.getString("vehicleName") + " " +
                rs.getString("vehicleType") + " " +
                rs.getDouble("rentPerDay") + " " +
                rs.getString("availability")
            );
        }
    }

    public Vehicle searchVehicle(int id) throws SQLException {
        String sql = "SELECT * FROM vehicles WHERE vehicleId=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            String type = rs.getString("vehicleType");
            int vehicleId = rs.getInt("vehicleId");
            String name = rs.getString("vehicleName");
            double rent = rs.getDouble("rentPerDay");
            String availability = rs.getString("availability");

            if (type.equalsIgnoreCase("Car"))
                return new Car(vehicleId, name, rent, availability);

            if (type.equalsIgnoreCase("Bike"))
                return new Bike(vehicleId, name, rent, availability);

            if (type.equalsIgnoreCase("Truck"))
                return new Truck(vehicleId, name, rent, availability);
        }

        System.out.println("Vehicle Not Found!");
        return null;
    }
    public void updateAvailability(int id, String status) throws SQLException {
        String sql = "UPDATE vehicles SET availability=? WHERE vehicleId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, status);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Availability Updated Successfully!");
        else
            System.out.println("Vehicle Not Found!");
    }
    public void deleteVehicle(int id) throws SQLException {
        String sql = "DELETE FROM vehicles WHERE vehicleId=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Vehicle Deleted Successfully!");
        else
            System.out.println("Vehicle Not Found!");
    }
}
