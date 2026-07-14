public class Patient extends User {
    private static int patientCount = 0;
    private String patientId;
    private String medicalHistory;
    private String bloodType;

    public Patient(String name, String email, String phoneNumber, String password) {
        super(name, email, phoneNumber, password, "PATIENT");
        patientCount++;
        this.patientId = "PAT" + (patientCount);
        this.userId = this.patientId;
        this.medicalHistory = "";
        this.bloodType = "";
    }

    public static int getPatientCount() {
        return patientCount;
    }

    public static void resetPatientCount() {
        patientCount = 0;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "patientId='" + patientId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", bloodType='" + bloodType + '\'' +
                '}';
    }
}
