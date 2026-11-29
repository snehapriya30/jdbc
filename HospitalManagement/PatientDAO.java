package HospitalManagement;
import java.sql.*;

public class PatientDAO {

    Connection con;

    public PatientDAO() throws Exception {
        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/hospital_db",
            "root", "sneha955"
        );
    }
    public void addPatient(Patient p) throws Exception {
        String sql = "INSERT INTO patients VALUES(?,?,?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, p.getPatientId());
        ps.setString(2, p.getName());
        ps.setInt(3, p.getAge());
        ps.setString(4, p.getDisease());
        ps.setString(5, p.getDoctorName());
        ps.setDouble(6, p.getConsultationFee());

        ps.executeUpdate();
        System.out.println("Patient Registered Successfully!");
    }
    public void displayPatients() throws Exception {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM patients");

        while (rs.next()) {
            Patient p = new Patient(
                rs.getInt("patientId"),
                rs.getString("patientName"),
                rs.getInt("age"),
                rs.getString("disease"),
                rs.getString("doctorName"),
                rs.getDouble("consultationFee")
            );

            p.displayDetails();
            System.out.println("-------------------");
        }
    }
    public void searchPatient(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM patients WHERE patientId=?"
        );

        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Patient p = new Patient(
                rs.getInt("patientId"),
                rs.getString("patientName"),
                rs.getInt("age"),
                rs.getString("disease"),
                rs.getString("doctorName"),
                rs.getDouble("consultationFee")
            );

            p.displayDetails();
        } else {
            System.out.println("Patient Not Found!");
        }
    }
    public void updateDoctor(int id, String doctor) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "UPDATE patients SET doctorName=? WHERE patientId=?"
        );

        ps.setString(1, doctor);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Doctor Assignment Updated!");
        else
            System.out.println("Patient Not Found!");
    }
    public void deletePatient(int id) throws Exception {
        PreparedStatement ps = con.prepareStatement(
            "DELETE FROM patients WHERE patientId=?"
        );

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0)
            System.out.println("Patient Deleted Successfully!");
        else
            System.out.println("Patient Not Found!");
    }
}