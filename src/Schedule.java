import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Schedule {
    private static int scheduleCount = 0;
    private String scheduleId;
    private String doctorId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String roomNumber;
    private int maxAppointments;
    private int currentQueueNumber;
    private boolean isActive;

    public Schedule(String doctorId, LocalDateTime startTime, LocalDateTime endTime, 
                    String roomNumber, int maxAppointments) {
        scheduleCount++;
        this.scheduleId = "SCH" + scheduleCount;
        this.doctorId = doctorId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.roomNumber = roomNumber;
        this.maxAppointments = maxAppointments;
        this.currentQueueNumber = 0;
        this.isActive = true;
    }

    public static int getScheduleCount() {
        return scheduleCount;
    }

    public static void resetScheduleCount() {
        scheduleCount = 0;
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public int getMaxAppointments() {
        return maxAppointments;
    }

    public int getCurrentQueueNumber() {
        return currentQueueNumber;
    }

    public int getNextQueueNumber() {
        if (currentQueueNumber < maxAppointments) {
            currentQueueNumber++;
            return currentQueueNumber;
        }
        return -1;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public int getAvailableSlots() {
        return maxAppointments - currentQueueNumber;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "Schedule{" +
                "scheduleId='" + scheduleId + '\'' +
                ", doctorId='" + doctorId + '\'' +
                ", startTime=" + startTime.format(formatter) +
                ", endTime=" + endTime.format(formatter) +
                ", roomNumber='" + roomNumber + '\'' +
                ", maxAppointments=" + maxAppointments +
                ", currentQueueNumber=" + currentQueueNumber +
                ", availableSlots=" + getAvailableSlots() +
                ", isActive=" + isActive +
                '}';
    }
}
