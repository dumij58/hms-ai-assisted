import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Appointment {
    private static int appointmentCount = 0;
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private String scheduleId;
    private LocalDateTime appointmentDateTime;
    private String status;
    private int queueNumber;
    private String notes;

    public enum AppointmentStatus {
        BOOKED, COMPLETED, CANCELLED
    }

    public Appointment(String patientId, String doctorId, String scheduleId, 
                       LocalDateTime appointmentDateTime, int queueNumber) {
        appointmentCount++;
        this.appointmentId = "APT" + appointmentCount;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.scheduleId = scheduleId;
        this.appointmentDateTime = appointmentDateTime;
        this.queueNumber = queueNumber;
        this.status = AppointmentStatus.BOOKED.name();
        this.notes = "";
    }

    public static int getAppointmentCount() {
        return appointmentCount;
    }

    public static void resetAppointmentCount() {
        appointmentCount = 0;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getQueueNumber() {
        return queueNumber;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "Appointment{" +
                "appointmentId='" + appointmentId + '\'' +
                ", patientId='" + patientId + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", scheduleId='" + scheduleId + '\'' +
                ", appointmentDateTime=" + appointmentDateTime.format(formatter) +
                ", status='" + status + '\'' +
                ", queueNumber=" + queueNumber +
                ", notes='" + notes + '\'' +
                '}';
    }
}
