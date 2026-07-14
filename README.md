# Hospital Management System (HMS)

A comprehensive Java-based Hospital Management System with role-based authentication, appointment scheduling, and reporting capabilities.

## Features

### 1. **Authentication & Authorization**
- Login system with username and password
- Role-based access control (Admin, Doctor, Patient)
- User registration for Patients and Doctors
- Password and email management for all users

### 2. **User Roles & Permissions**

#### Admin
- CRUD operations on all users
- View all users, appointments, and schedules
- Deactivate or delete schedules
- Generate system reports and statistics
- Delete user accounts

#### Doctor
- Register and maintain profile
- Create and manage schedules (date, time, room number, max appointments)
- View assigned appointments with patient details
- Update appointment status (COMPLETED, CANCELLED)
- Add notes to appointments
- View personal schedules and appointments
- Change password and email

#### Patient
- Register and maintain profile
- Search for doctors by name or specialization
- View available schedules and book appointments
- Automatic queue number assignment
- View all personal appointments
- Cancel booked appointments
- Update medical history and blood type
- Change password and email

### 3. **Core System Features**

#### Appointment Management
- Search appointments by doctor name or specialization
- Real-time queue number assignment
- Multiple appointment statuses (BOOKED, COMPLETED, CANCELLED)
- Appointment notes and tracking

#### Schedule Management
- Doctor-specific schedule creation with:
  - Start and end date/time
  - Room number assignment
  - Maximum capacity settings
  - Queue tracking with automatic numbering
- Available slots calculation
- Schedule activation/deactivation

#### Data Management
- **In-memory storage** (all data persists during session)
- Automatic ID generation for all entities
- Entity counting for reporting

#### Reporting
- Basic statistics report (counts of all entities)
- Detailed statistics report with averages
- User type breakdown percentages

## System Architecture

### Class Structure

```
User (Abstract Parent Class)
├── Admin
├── Doctor (with specialization and license)
└── Patient (with blood type and medical history)

Schedule
- Tracks doctor's availability
- Manages queue numbers for appointments

Appointment
- Links patient to doctor and schedule
- Maintains appointment status and queue position

HMSDataManager
- Central data management (in-memory)
- User, schedule, and appointment CRUD operations

HMSReport (implements ReportGenerator)
- Generates various system statistics reports

Main
- Main menu-driven interface
- Role-based menu systems for each user type
```

## File Structure

```
HMS-AI-Assisted/src/
├── User.java              # Abstract parent class
├── Admin.java             # Admin user class
├── Doctor.java            # Doctor user class
├── Patient.java           # Patient user class
├── Appointment.java       # Appointment entity
├── Schedule.java          # Doctor schedule entity
├── ReportGenerator.java   # Report interface
├── HMSReport.java         # Report implementation
├── HMSDataManager.java    # Central data manager
└── Main.java    # Main application with menus
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Terminal/Command Prompt

### Compilation
```bash
cd src
javac *.java
```

### Execution
```bash
java Main
```

## Default Admin Credentials
- **Username**: `admin`
- **Password**: `admin123`

## Usage Examples

### 1. Register as Patient
```
From Main Menu:
1. Select "Register as Patient"
2. Enter your details (name, email, phone, password)
3. Optional: Enter blood type
4. You'll receive a Patient ID
5. Login with your credentials
```

### 2. Register as Doctor
```
From Main Menu:
1. Select "Register as Doctor"
2. Enter your details (name, email, phone, password, specialization, license)
3. You'll receive a Doctor ID
4. Login with your credentials
```

### 3. Doctor Adds a Schedule
```
As Doctor:
1. Select "Add Schedule"
2. Enter start date/time (format: yyyy-MM-dd HH:mm)
3. Enter end date/time
4. Enter room number
5. Enter maximum appointments allowed
6. Schedule is created with auto-incremented ID
```

### 4. Patient Books Appointment
```
As Patient:
1. Select "Search and Book Appointment"
2. Search by doctor name or specialization
3. Select desired doctor
4. View available schedules for that doctor
5. Select schedule - queue number auto-assigned
6. Appointment confirmed with ID and queue number
```

### 5. Doctor Views Appointments
```
As Doctor:
1. Select "View My Appointments"
2. See all appointments for your schedules
3. Select appointment to update status or add notes
```

### 6. Generate Reports
```
As Admin:
1. Select "Generate Reports"
2. Choose report type:
   - Basic Statistics (user and entity counts)
   - Detailed Statistics (with averages and percentages)
   - User Type Breakdown (percentage distribution)
```

## Key Specifications

### ID Naming Convention
- **Admin**: ADM + sequential number (e.g., ADM1, ADM2)
- **Doctor**: DOC + sequential number (e.g., DOC1, DOC2)
- **Patient**: PAT + sequential number (e.g., PAT1, PAT2)
- **Schedule**: SCH + sequential number (e.g., SCH1, SCH2)
- **Appointment**: APT + sequential number (e.g., APT1, APT2)

### Date/Time Format
- Format: `yyyy-MM-dd HH:mm`
- Examples: `2024-12-25 14:30`, `2024-07-14 09:00`

### Queue Number System
- Automatically incremented with each new appointment
- Starts at 1 for each schedule
- Cannot exceed schedule's maximum capacity
- Visible to both doctor and patient

### Appointment Status Values
- **BOOKED**: Initial status when appointment is created
- **COMPLETED**: Doctor marks appointment as completed
- **CANCELLED**: Patient or Doctor cancels the appointment

## Limitations

- All data stored in memory (lost on application exit)
- No database persistence
- Single-threaded application
- No email notifications
- No payment processing
- No multi-language support

## Future Enhancements

- Database integration (SQL/NoSQL)
- Persistent file storage
- Email notification system
- SMS reminders for appointments
- Patient medical records with history
- Prescription management
- Billing and payment integration
- Multi-location support
- Advanced analytics and reporting
- User authentication with JWT tokens
- REST API implementation

## Security Notes

- Passwords stored as plain text (for demonstration)
- No encryption implemented
- No SQL injection protection (N/A - no database)
- Should use proper password hashing in production

## Developer Notes

### Class Responsibilities

- **User.java**: Base class with common user properties and static count
- **Admin/Doctor/Patient**: Extend User with role-specific attributes
- **Schedule**: Manages doctor availability and queue tracking
- **Appointment**: Links patients to doctors and schedules
- **HMSDataManager**: Handles all CRUD operations and searches
- **HMSReport**: Implements reporting interface
- **Main**: Main menu system and user interactions

### Key Design Patterns

- **Inheritance**: User hierarchy for different roles
- **Interface Implementation**: ReportGenerator contract
- **Static Counters**: Track entity counts for reporting
- **Collection Management**: ArrayList for in-memory storage
- **Stream API**: Filtering and searching operations

## Support & Contact

For issues or suggestions, please refer to the project documentation or contact the development team.

---

**Version**: 1.0  
**Last Updated**: July 2024
