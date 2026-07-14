public class Doctor extends User {
    private static int doctorCount = 0;
    private String doctorId;
    private String specialization;
    private String licenseNumber;

    public Doctor(String username, String name, String email, String phoneNumber, String password,
                  String specialization, String licenseNumber) {
        super(username, name, email, phoneNumber, password, "DOCTOR");
        doctorCount++;
        this.doctorId = "DOC" + (doctorCount);
        this.userId = this.doctorId;
        this.specialization = specialization;
        this.licenseNumber = licenseNumber;
    }

    public static int getDoctorCount() {
        return doctorCount;
    }

    public static void resetDoctorCount() {
        doctorCount = 0;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "doctorId='" + doctorId + '\'' +
                ", username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", specialization='" + specialization + '\'' +
                ", licenseNumber='" + licenseNumber + '\'' +
                '}';
    }
}
