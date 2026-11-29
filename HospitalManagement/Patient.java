package HospitalManagement;
public class Patient extends Person {
    private int patientId;
    private String disease;
    private String doctorName;
    private double consultationFee;

    public Patient(int id, String name, int age, String disease, String doctorName, double fee) {
        super(name, age);
        this.patientId = id;
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = fee;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getDisease() {
        return disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Patient ID: " + patientId);
        System.out.println("Disease: " + disease);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}
