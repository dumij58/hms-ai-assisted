public class HMSReport implements ReportGenerator {

    @Override
    public void generateReport() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("HOSPITAL MANAGEMENT SYSTEM - STATISTICS REPORT");
        System.out.println("=".repeat(50));
        System.out.println("Total Users Created: " + User.getUserCount());
        System.out.println("  - Admins: " + Admin.getAdminCount());
        System.out.println("  - Doctors: " + Doctor.getDoctorCount());
        System.out.println("  - Patients: " + Patient.getPatientCount());
        System.out.println("Total Schedules Created: " + Schedule.getScheduleCount());
        System.out.println("Total Appointments Created: " + Appointment.getAppointmentCount());
        System.out.println("=".repeat(50) + "\n");
    }

    @Override
    public void generateDetailedReport() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("HOSPITAL MANAGEMENT SYSTEM - DETAILED STATISTICS REPORT");
        System.out.println("=".repeat(60));
        System.out.println("USER STATISTICS:");
        System.out.println("  Total Users: " + User.getUserCount());
        System.out.println("    - Admins: " + Admin.getAdminCount());
        System.out.println("    - Doctors: " + Doctor.getDoctorCount());
        System.out.println("    - Patients: " + Patient.getPatientCount());
        System.out.println("\nSCHEDULE & APPOINTMENT STATISTICS:");
        System.out.println("  Total Schedules Created: " + Schedule.getScheduleCount());
        System.out.println("  Total Appointments Created: " + Appointment.getAppointmentCount());
        
        if (Appointment.getAppointmentCount() > 0) {
            double avgApptsPerSchedule = (double) Appointment.getAppointmentCount() / 
                                         (Schedule.getScheduleCount() > 0 ? Schedule.getScheduleCount() : 1);
            System.out.println("  Average Appointments per Schedule: " + 
                             String.format("%.2f", avgApptsPerSchedule));
        }
        
        System.out.println("\nREPORT GENERATED AT: " + java.time.LocalDateTime.now());
        System.out.println("=".repeat(60) + "\n");
    }

    public void generateUserTypeBreakdown() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("USER TYPE BREAKDOWN");
        System.out.println("=".repeat(50));
        int totalUsers = User.getUserCount();
        if (totalUsers > 0) {
            System.out.println(String.format("Admins: %.2f%%", (Admin.getAdminCount() * 100.0 / totalUsers)));
            System.out.println(String.format("Doctors: %.2f%%", (Doctor.getDoctorCount() * 100.0 / totalUsers)));
            System.out.println(String.format("Patients: %.2f%%", (Patient.getPatientCount() * 100.0 / totalUsers)));
        }
        System.out.println("=".repeat(50) + "\n");
    }
}
