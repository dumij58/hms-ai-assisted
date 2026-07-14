import java.util.*;

public class HMSDataManager {
    private List<User> users;
    private List<Doctor> doctors;
    private List<Patient> patients;
    private List<Admin> admins;
    private List<Schedule> schedules;
    private List<Appointment> appointments;

    public HMSDataManager() {
        this.users = new ArrayList<>();
        this.doctors = new ArrayList<>();
        this.patients = new ArrayList<>();
        this.admins = new ArrayList<>();
        this.schedules = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }

    // User Management
    public void addUser(User user) {
        users.add(user);
        if (user instanceof Doctor) {
            doctors.add((Doctor) user);
        } else if (user instanceof Patient) {
            patients.add((Patient) user);
        } else if (user instanceof Admin) {
            admins.add((Admin) user);
        }
    }

    public User findUserByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }

    public User findUserById(String userId) {
        return users.stream()
                .filter(u -> u.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }

    public boolean authenticateUser(String username, String password) {
        User user = findUserByUsername(username);
        return user != null && user.getPassword().equals(password);
    }

    public User loginUser(String username, String password) {
        User user = findUserByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors);
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }

    public List<Admin> getAllAdmins() {
        return new ArrayList<>(admins);
    }

    public boolean deleteUser(String userId) {
        User user = findUserById(userId);
        if (user != null) {
            users.remove(user);
            if (user instanceof Doctor) {
                doctors.remove(user);
            } else if (user instanceof Patient) {
                patients.remove(user);
            } else if (user instanceof Admin) {
                admins.remove(user);
            }
            return true;
        }
        return false;
    }

    // Schedule Management
    public void addSchedule(Schedule schedule) {
        schedules.add(schedule);
    }

    public Schedule findScheduleById(String scheduleId) {
        return schedules.stream()
                .filter(s -> s.getScheduleId().equals(scheduleId))
                .findFirst()
                .orElse(null);
    }

    public List<Schedule> findSchedulesByDoctorId(String doctorId) {
        return schedules.stream()
                .filter(s -> s.getDoctorId().equals(doctorId) && s.isActive())
                .toList();
    }

    public List<Schedule> getAllSchedules() {
        return new ArrayList<>(schedules);
    }

    public List<Schedule> getActiveSchedules() {
        return schedules.stream()
                .filter(Schedule::isActive)
                .toList();
    }

    public boolean deleteSchedule(String scheduleId) {
        Schedule schedule = findScheduleById(scheduleId);
        if (schedule != null) {
            schedules.remove(schedule);
            return true;
        }
        return false;
    }

    public boolean updateSchedule(String scheduleId, Schedule updatedSchedule) {
        Schedule schedule = findScheduleById(scheduleId);
        if (schedule != null) {
            schedules.remove(schedule);
            schedules.add(updatedSchedule);
            return true;
        }
        return false;
    }

    // Appointment Management
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public Appointment findAppointmentById(String appointmentId) {
        return appointments.stream()
                .filter(a -> a.getAppointmentId().equals(appointmentId))
                .findFirst()
                .orElse(null);
    }

    public List<Appointment> findAppointmentsByPatientId(String patientId) {
        return appointments.stream()
                .filter(a -> a.getPatientId().equals(patientId))
                .toList();
    }

    public List<Appointment> findAppointmentsByDoctorId(String doctorId) {
        return appointments.stream()
                .filter(a -> a.getDoctorId().equals(doctorId))
                .toList();
    }

    public List<Appointment> findAppointmentsByScheduleId(String scheduleId) {
        return appointments.stream()
                .filter(a -> a.getScheduleId().equals(scheduleId))
                .toList();
    }

    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }

    public boolean deleteAppointment(String appointmentId) {
        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment != null) {
            appointments.remove(appointment);
            return true;
        }
        return false;
    }

    public boolean updateAppointment(String appointmentId, Appointment updatedAppointment) {
        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment != null) {
            appointments.remove(appointment);
            appointments.add(updatedAppointment);
            return true;
        }
        return false;
    }

    public void clearAllData() {
        users.clear();
        doctors.clear();
        patients.clear();
        admins.clear();
        schedules.clear();
        appointments.clear();
    }
}
