import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class HMSApplication {
    private static HMSDataManager dataManager;
    private static HMSReport reporter;
    private static Scanner scanner;
    private static User currentUser;
    private static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        initialize();
        mainMenu();
        scanner.close();
    }

    private static void initialize() {
        dataManager = new HMSDataManager();
        reporter = new HMSReport();
        scanner = new Scanner(System.in);
        currentUser = null;
        
        // Add default admin for testing
        Admin defaultAdmin = new Admin("admin", "Admin User", "admin@hms.com", "0000000000", "admin123");
        dataManager.addUser(defaultAdmin);
    }

    private static void mainMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("HOSPITAL MANAGEMENT SYSTEM - MAIN MENU");
            System.out.println("=".repeat(50));
            
            if (currentUser == null) {
                System.out.println("1. Login");
                System.out.println("2. Register as Patient");
                System.out.println("3. Register as Doctor");
                System.out.println("4. View System Report");
                System.out.println("5. Exit");
                System.out.print("Select an option: ");
                
                String choice = scanner.nextLine().trim();
                
                switch (choice) {
                    case "1":
                        loginMenu();
                        break;
                    case "2":
                        registerPatient();
                        break;
                    case "3":
                        registerDoctor();
                        break;
                    case "4":
                        reporter.generateReport();
                        break;
                    case "5":
                        running = false;
                        System.out.println("\nThank you for using HMS. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } else {
                // User is logged in, show role-based menu
                if (currentUser instanceof Admin) {
                    adminMenu();
                } else if (currentUser instanceof Doctor) {
                    doctorMenu();
                } else if (currentUser instanceof Patient) {
                    patientMenu();
                }
                running = false;
            }
        }
    }

    private static void loginMenu() {
        System.out.println("\n--- LOGIN ---");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        User user = dataManager.loginUser(username, password);
        if (user != null) {
            currentUser = user;
            System.out.println("\nLogin successful! Welcome " + user.getName());
        } else {
            System.out.println("\nInvalid username or password. Please try again.");
        }
    }

    private static void registerPatient() {
        System.out.println("\n--- PATIENT REGISTRATION ---");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        if (dataManager.findUserByUsername(username) != null) {
            System.out.println("Username already taken!");
            return;
        }
        
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Enter blood type (optional): ");
        String bloodType = scanner.nextLine().trim();
        
        Patient patient = new Patient(username, name, email, phoneNumber, password);
        if (!bloodType.isEmpty()) {
            patient.setBloodType(bloodType);
        }
        
        dataManager.addUser(patient);
        System.out.println("\nRegistration successful! Your Patient ID: " + patient.getPatientId());
        System.out.println("You can now login with your username and password.");
    }

    private static void registerDoctor() {
        System.out.println("\n--- DOCTOR REGISTRATION ---");
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        if (dataManager.findUserByUsername(username) != null) {
            System.out.println("Username already taken!");
            return;
        }
        
        System.out.print("Enter full name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter phone number: ");
        String phoneNumber = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Enter specialization: ");
        String specialization = scanner.nextLine().trim();
        System.out.print("Enter license number: ");
        String licenseNumber = scanner.nextLine().trim();
        
        Doctor doctor = new Doctor(username, name, email, phoneNumber, password, specialization, licenseNumber);
        dataManager.addUser(doctor);
        System.out.println("\nRegistration successful! Your Doctor ID: " + doctor.getDoctorId());
        System.out.println("You can now login with your username and password.");
    }

    private static void adminMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("ADMIN MENU - Welcome " + currentUser.getName());
            System.out.println("=".repeat(50));
            System.out.println("1. View All Users");
            System.out.println("2. Delete User");
            System.out.println("3. Manage Schedules");
            System.out.println("4. View All Appointments");
            System.out.println("5. Generate Reports");
            System.out.println("6. Change Password");
            System.out.println("7. Change Email");
            System.out.println("8. Logout");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    viewAllUsers();
                    break;
                case "2":
                    deleteUser();
                    break;
                case "3":
                    adminManageSchedules();
                    break;
                case "4":
                    viewAllAppointments();
                    break;
                case "5":
                    adminReportMenu();
                    break;
                case "6":
                    changePassword();
                    break;
                case "7":
                    changeEmail();
                    break;
                case "8":
                    currentUser = null;
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void doctorMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("DOCTOR MENU - Welcome " + currentUser.getName());
            System.out.println("=".repeat(50));
            System.out.println("1. Add Schedule");
            System.out.println("2. View My Schedules");
            System.out.println("3. View My Appointments");
            System.out.println("4. Update Appointment Status");
            System.out.println("5. View Doctor Profile");
            System.out.println("6. Change Password");
            System.out.println("7. Change Email");
            System.out.println("8. Logout");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    addSchedule();
                    break;
                case "2":
                    viewMySchedules();
                    break;
                case "3":
                    viewMyAppointments();
                    break;
                case "4":
                    updateAppointmentStatus();
                    break;
                case "5":
                    viewDoctorProfile();
                    break;
                case "6":
                    changePassword();
                    break;
                case "7":
                    changeEmail();
                    break;
                case "8":
                    currentUser = null;
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void patientMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("PATIENT MENU - Welcome " + currentUser.getName());
            System.out.println("=".repeat(50));
            System.out.println("1. Search and Book Appointment");
            System.out.println("2. View My Appointments");
            System.out.println("3. Cancel Appointment");
            System.out.println("4. View Patient Profile");
            System.out.println("5. Update Medical History");
            System.out.println("6. Change Password");
            System.out.println("7. Change Email");
            System.out.println("8. Logout");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    searchAndBookAppointment();
                    break;
                case "2":
                    viewPatientAppointments();
                    break;
                case "3":
                    cancelAppointment();
                    break;
                case "4":
                    viewPatientProfile();
                    break;
                case "5":
                    updateMedicalHistory();
                    break;
                case "6":
                    changePassword();
                    break;
                case "7":
                    changeEmail();
                    break;
                case "8":
                    currentUser = null;
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // ========== ADMIN FUNCTIONS ==========
    private static void viewAllUsers() {
        System.out.println("\n--- ALL USERS ---");
        List<User> users = dataManager.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            for (User user : users) {
                System.out.println(user);
            }
        }
    }

    private static void deleteUser() {
        System.out.println("\n--- DELETE USER ---");
        System.out.print("Enter User ID to delete: ");
        String userId = scanner.nextLine().trim();
        
        if (dataManager.deleteUser(userId)) {
            System.out.println("User deleted successfully.");
        } else {
            System.out.println("User not found.");
        }
    }

    private static void adminManageSchedules() {
        boolean managing = true;
        while (managing) {
            System.out.println("\n--- MANAGE SCHEDULES ---");
            System.out.println("1. View All Schedules");
            System.out.println("2. Delete Schedule");
            System.out.println("3. Deactivate Schedule");
            System.out.println("4. Back");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    List<Schedule> schedules = dataManager.getAllSchedules();
                    if (schedules.isEmpty()) {
                        System.out.println("No schedules found.");
                    } else {
                        for (Schedule schedule : schedules) {
                            System.out.println(schedule);
                        }
                    }
                    break;
                case "2":
                    System.out.print("Enter Schedule ID to delete: ");
                    String scheduleId = scanner.nextLine().trim();
                    if (dataManager.deleteSchedule(scheduleId)) {
                        System.out.println("Schedule deleted successfully.");
                    } else {
                        System.out.println("Schedule not found.");
                    }
                    break;
                case "3":
                    System.out.print("Enter Schedule ID to deactivate: ");
                    String schIdDeactivate = scanner.nextLine().trim();
                    Schedule schedule = dataManager.findScheduleById(schIdDeactivate);
                    if (schedule != null) {
                        schedule.setActive(false);
                        System.out.println("Schedule deactivated successfully.");
                    } else {
                        System.out.println("Schedule not found.");
                    }
                    break;
                case "4":
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void viewAllAppointments() {
        System.out.println("\n--- ALL APPOINTMENTS ---");
        List<Appointment> appointments = dataManager.getAllAppointments();
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment appointment : appointments) {
                System.out.println(appointment);
            }
        }
    }

    private static void adminReportMenu() {
        System.out.println("\n--- GENERATE REPORTS ---");
        System.out.println("1. Basic Statistics Report");
        System.out.println("2. Detailed Statistics Report");
        System.out.println("3. User Type Breakdown");
        System.out.print("Select an option: ");
        
        String choice = scanner.nextLine().trim();
        
        switch (choice) {
            case "1":
                reporter.generateReport();
                break;
            case "2":
                reporter.generateDetailedReport();
                break;
            case "3":
                reporter.generateUserTypeBreakdown();
                break;
            default:
                System.out.println("Invalid option.");
        }
    }

    // ========== DOCTOR FUNCTIONS ==========
    private static void addSchedule() {
        System.out.println("\n--- ADD SCHEDULE ---");
        Doctor doctor = (Doctor) currentUser;
        
        try {
            System.out.print("Enter start date and time (yyyy-MM-dd HH:mm): ");
            String startStr = scanner.nextLine().trim();
            LocalDateTime startTime = LocalDateTime.parse(startStr, dateTimeFormatter);
            
            System.out.print("Enter end date and time (yyyy-MM-dd HH:mm): ");
            String endStr = scanner.nextLine().trim();
            LocalDateTime endTime = LocalDateTime.parse(endStr, dateTimeFormatter);
            
            if (endTime.isBefore(startTime)) {
                System.out.println("End time must be after start time.");
                return;
            }
            
            System.out.print("Enter room number: ");
            String roomNumber = scanner.nextLine().trim();
            
            System.out.print("Enter maximum appointments allowed: ");
            int maxAppointments = Integer.parseInt(scanner.nextLine().trim());
            
            Schedule schedule = new Schedule(doctor.getDoctorId(), startTime, endTime, 
                                            roomNumber, maxAppointments);
            dataManager.addSchedule(schedule);
            System.out.println("\nSchedule created successfully!");
            System.out.println("Schedule ID: " + schedule.getScheduleId());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date/time format. Please use yyyy-MM-dd HH:mm");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        }
    }

    private static void viewMySchedules() {
        System.out.println("\n--- MY SCHEDULES ---");
        Doctor doctor = (Doctor) currentUser;
        List<Schedule> schedules = dataManager.findSchedulesByDoctorId(doctor.getDoctorId());
        
        if (schedules.isEmpty()) {
            System.out.println("No schedules found.");
        } else {
            for (Schedule schedule : schedules) {
                System.out.println(schedule);
            }
        }
    }

    private static void viewMyAppointments() {
        System.out.println("\n--- MY APPOINTMENTS ---");
        Doctor doctor = (Doctor) currentUser;
        List<Appointment> appointments = dataManager.findAppointmentsByDoctorId(doctor.getDoctorId());
        
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment appointment : appointments) {
                System.out.println(appointment);
            }
        }
    }

    private static void updateAppointmentStatus() {
        System.out.println("\n--- UPDATE APPOINTMENT STATUS ---");
        Doctor doctor = (Doctor) currentUser;
        
        System.out.print("Enter appointment ID: ");
        String appointmentId = scanner.nextLine().trim();
        
        Appointment appointment = dataManager.findAppointmentById(appointmentId);
        if (appointment != null && appointment.getDoctorId().equals(doctor.getDoctorId())) {
            System.out.println("Current Status: " + appointment.getStatus());
            System.out.println("1. Mark as COMPLETED");
            System.out.println("2. Mark as CANCELLED");
            System.out.println("3. Add/Update Notes");
            System.out.print("Select an option: ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    appointment.setStatus("COMPLETED");
                    System.out.println("Appointment marked as completed.");
                    break;
                case "2":
                    appointment.setStatus("CANCELLED");
                    System.out.println("Appointment marked as cancelled.");
                    break;
                case "3":
                    System.out.print("Enter notes: ");
                    String notes = scanner.nextLine().trim();
                    appointment.setNotes(notes);
                    System.out.println("Notes added successfully.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } else {
            System.out.println("Appointment not found or access denied.");
        }
    }

    private static void viewDoctorProfile() {
        System.out.println("\n--- DOCTOR PROFILE ---");
        Doctor doctor = (Doctor) currentUser;
        System.out.println("Doctor ID: " + doctor.getDoctorId());
        System.out.println("Username: " + doctor.getUsername());
        System.out.println("Name: " + doctor.getName());
        System.out.println("Email: " + doctor.getEmail());
        System.out.println("Phone: " + doctor.getPhoneNumber());
        System.out.println("Specialization: " + doctor.getSpecialization());
        System.out.println("License Number: " + doctor.getLicenseNumber());
    }

    // ========== PATIENT FUNCTIONS ==========
    private static void searchAndBookAppointment() {
        System.out.println("\n--- SEARCH AND BOOK APPOINTMENT ---");
        Patient patient = (Patient) currentUser;
        
        System.out.println("\n1. Search by Doctor");
        System.out.println("2. Search by Specialization");
        System.out.print("Select search type: ");
        String searchType = scanner.nextLine().trim();
        
        List<Doctor> doctors = null;
        
        if ("1".equals(searchType)) {
            System.out.print("Enter doctor username or name: ");
            String query = scanner.nextLine().trim().toLowerCase();
            doctors = dataManager.getAllDoctors().stream()
                    .filter(d -> d.getUsername().toLowerCase().contains(query) || 
                               d.getName().toLowerCase().contains(query))
                    .toList();
        } else if ("2".equals(searchType)) {
            System.out.print("Enter specialization: ");
            String specialization = scanner.nextLine().trim().toLowerCase();
            doctors = dataManager.getAllDoctors().stream()
                    .filter(d -> d.getSpecialization().toLowerCase().contains(specialization))
                    .toList();
        }
        
        if (doctors == null || doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        
        System.out.println("\nFound Doctors:");
        for (int i = 0; i < doctors.size(); i++) {
            System.out.println((i + 1) + ". " + doctors.get(i).getName() + 
                             " (" + doctors.get(i).getSpecialization() + ")");
        }
        
        System.out.print("Select doctor (number): ");
        try {
            int doctorIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (doctorIndex < 0 || doctorIndex >= doctors.size()) {
                System.out.println("Invalid selection.");
                return;
            }
            
            Doctor selectedDoctor = doctors.get(doctorIndex);
            List<Schedule> schedules = dataManager.findSchedulesByDoctorId(selectedDoctor.getDoctorId());
            
            if (schedules.isEmpty()) {
                System.out.println("No available schedules for this doctor.");
                return;
            }
            
            System.out.println("\nAvailable Schedules:");
            for (int i = 0; i < schedules.size(); i++) {
                Schedule sch = schedules.get(i);
                System.out.println((i + 1) + ". " + sch);
            }
            
            System.out.print("Select schedule (number): ");
            int scheduleIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (scheduleIndex < 0 || scheduleIndex >= schedules.size()) {
                System.out.println("Invalid selection.");
                return;
            }
            
            Schedule selectedSchedule = schedules.get(scheduleIndex);
            
            if (selectedSchedule.getAvailableSlots() <= 0) {
                System.out.println("No available slots in this schedule.");
                return;
            }
            
            int queueNo = selectedSchedule.getNextQueueNumber();
            Appointment appointment = new Appointment(patient.getPatientId(), 
                                                     selectedDoctor.getDoctorId(),
                                                     selectedSchedule.getScheduleId(),
                                                     selectedSchedule.getStartTime(),
                                                     queueNo);
            dataManager.addAppointment(appointment);
            
            System.out.println("\nAppointment booked successfully!");
            System.out.println("Appointment ID: " + appointment.getAppointmentId());
            System.out.println("Queue Number: " + queueNo);
            System.out.println(appointment);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private static void viewPatientAppointments() {
        System.out.println("\n--- MY APPOINTMENTS ---");
        Patient patient = (Patient) currentUser;
        List<Appointment> appointments = dataManager.findAppointmentsByPatientId(patient.getPatientId());
        
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment appointment : appointments) {
                Doctor doc = (Doctor) dataManager.findUserById(appointment.getDoctorId());
                System.out.println("\n" + appointment);
                if (doc != null) {
                    System.out.println("Doctor: " + doc.getName() + " (" + doc.getSpecialization() + ")");
                }
            }
        }
    }

    private static void cancelAppointment() {
        System.out.println("\n--- CANCEL APPOINTMENT ---");
        Patient patient = (Patient) currentUser;
        
        System.out.print("Enter appointment ID to cancel: ");
        String appointmentId = scanner.nextLine().trim();
        
        Appointment appointment = dataManager.findAppointmentById(appointmentId);
        if (appointment != null && appointment.getPatientId().equals(patient.getPatientId())) {
            if ("BOOKED".equals(appointment.getStatus())) {
                appointment.setStatus("CANCELLED");
                System.out.println("Appointment cancelled successfully.");
            } else {
                System.out.println("Cannot cancel a " + appointment.getStatus() + " appointment.");
            }
        } else {
            System.out.println("Appointment not found or access denied.");
        }
    }

    private static void viewPatientProfile() {
        System.out.println("\n--- PATIENT PROFILE ---");
        Patient patient = (Patient) currentUser;
        System.out.println("Patient ID: " + patient.getPatientId());
        System.out.println("Username: " + patient.getUsername());
        System.out.println("Name: " + patient.getName());
        System.out.println("Email: " + patient.getEmail());
        System.out.println("Phone: " + patient.getPhoneNumber());
        System.out.println("Blood Type: " + (patient.getBloodType().isEmpty() ? "Not specified" : patient.getBloodType()));
        System.out.println("Medical History: " + (patient.getMedicalHistory().isEmpty() ? "None" : patient.getMedicalHistory()));
    }

    private static void updateMedicalHistory() {
        System.out.println("\n--- UPDATE MEDICAL HISTORY ---");
        Patient patient = (Patient) currentUser;
        System.out.println("Current Medical History: " + 
                         (patient.getMedicalHistory().isEmpty() ? "None" : patient.getMedicalHistory()));
        System.out.print("Enter new medical history: ");
        String medicalHistory = scanner.nextLine().trim();
        patient.setMedicalHistory(medicalHistory);
        System.out.println("Medical history updated successfully.");
    }

    // ========== COMMON FUNCTIONS ==========
    private static void changePassword() {
        System.out.println("\n--- CHANGE PASSWORD ---");
        System.out.print("Enter current password: ");
        String currentPassword = scanner.nextLine().trim();
        
        if (!currentUser.getPassword().equals(currentPassword)) {
            System.out.println("Current password is incorrect.");
            return;
        }
        
        System.out.print("Enter new password: ");
        String newPassword = scanner.nextLine().trim();
        System.out.print("Confirm new password: ");
        String confirmPassword = scanner.nextLine().trim();
        
        if (!newPassword.equals(confirmPassword)) {
            System.out.println("Passwords do not match.");
            return;
        }
        
        currentUser.setPassword(newPassword);
        System.out.println("Password changed successfully.");
    }

    private static void changeEmail() {
        System.out.println("\n--- CHANGE EMAIL ---");
        System.out.print("Enter current password to verify: ");
        String password = scanner.nextLine().trim();
        
        if (!currentUser.getPassword().equals(password)) {
            System.out.println("Password is incorrect.");
            return;
        }
        
        System.out.print("Enter new email: ");
        String newEmail = scanner.nextLine().trim();
        
        currentUser.setEmail(newEmail);
        System.out.println("Email changed successfully.");
    }
}
