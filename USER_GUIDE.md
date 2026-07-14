# HMS User Guide

## Quick Start

### 1. Running the Application
```bash
cd src
java Main
```

### 2. First-Time Users

#### Option A: Login with Default Admin Account
- Email: `admin@hms.com`
- Password: `admin123`

#### Option B: Register as New Patient
- Choose "Register as Patient" from main menu
- Provide: Name, Email, Phone Number, Password
- Optional: Blood Type
- Receive: Patient ID (e.g., PAT1)

#### Option C: Register as New Doctor
- Choose "Register as Doctor" from main menu
- Provide: Name, Email, Phone Number, Password, Specialization, License Number
- Receive: Doctor ID (e.g., DOC1)

---

## Role-Based Workflows

### ADMIN WORKFLOW

#### Menu Options:
1. **View All Users**
   - Displays complete list of all registered users
   - Shows: User ID, Name, Email, Phone, Role
   - Use: For system monitoring and audits

2. **Delete User**
   - Remove user from system
   - Input: User ID to delete
   - Warning: Cannot be undone

3. **Manage Schedules**
   - View all schedules in system
   - Delete specific schedules
   - Deactivate schedules without deleting
   - Input: Schedule ID for actions
   - Useful: For schedule maintenance and troubleshooting

4. **View All Appointments**
   - See all appointments in the system
   - Shows: Appointment ID, Patient, Doctor, Status, Queue Number
   - Use: For system overview and analytics

5. **Generate Reports**
   - **Basic Statistics**: User count by type, total schedules/appointments
   - **Detailed Statistics**: Includes averages and calculations
   - **User Type Breakdown**: Percentage distribution of users
   - Shows: Generated timestamp

6. **Change Password**
   - Update your admin password
   - Requires: Current password verification
   - Confirm: New password twice

7. **Change Email**
   - Update your admin email
   - Requires: Password verification
   - Validates: New email not already in use

8. **Logout**
   - Exit admin menu
   - Return to main menu
   - Sessions don't persist after exit

---

### DOCTOR WORKFLOW

#### Menu Options:
1. **Add Schedule**
   - Create new availability schedule
   - Input Format:
     - Start Date/Time: `yyyy-MM-dd HH:mm` (e.g., 2024-12-25 09:00)
     - End Date/Time: `yyyy-MM-dd HH:mm` (e.g., 2024-12-25 17:00)
     - Room Number: Any string (e.g., "A101", "Room 5")
     - Max Appointments: Number (e.g., 20)
   - Receive: Schedule ID (e.g., SCH1)
   - Rules: End time must be after start time

2. **View My Schedules**
   - See all your active schedules
   - Shows: Schedule ID, Time Range, Room, Capacity, Queue Status
   - Displays: Available slots remaining

3. **View My Appointments**
   - List all appointments assigned to you
   - Shows: Patient ID, Date/Time, Status, Queue Number
   - Includes: Doctor notes if any

4. **Update Appointment Status**
   - Mark appointment as COMPLETED or CANCELLED
   - Add/Update consultation notes
   - Input: Appointment ID
   - Options:
     - Mark COMPLETED (when patient seen)
     - Mark CANCELLED (if cancelled)
     - Add notes (medical observations)

5. **View Doctor Profile**
   - Display your profile information
   - Shows: Doctor ID, Name, Email, Phone, Specialization, License Number
   - Read-only: Use other options to edit

6. **Change Password**
   - Update your password
   - Security: Current password required
   - Confirmation: Must match new password twice

7. **Change Email**
   - Update your email address
   - Verification: Password confirmation required
   - Validation: Email must be unique

8. **Logout**
   - Exit doctor menu
   - Return to main menu

#### Typical Doctor Workflow:
1. Login to system
2. Add new schedule for your availability
3. Wait for patients to book appointments
4. View your appointments
5. Update status after seeing patients
6. Add medical notes for reference

---

### PATIENT WORKFLOW

#### Menu Options:
1. **Search and Book Appointment**
   - Search for doctors
   - Two search methods:
     a) By Doctor: Enter doctor ID or name (partial match OK)
     b) By Specialization: Find all doctors in specialty
   - Process:
     - System displays matching doctors
     - Select doctor from list (numbered)
     - View their available schedules
     - Select schedule (numbered)
     - Appointment auto-booked with queue number
   - Receive: Appointment ID and Queue Number

2. **View My Appointments**
   - See all your current appointments
   - Shows: Appointment ID, Doctor Name, Status, Queue Number, Date/Time
   - Use: For appointment reminders and tracking

3. **Cancel Appointment**
   - Cancel a BOOKED appointment
   - Input: Appointment ID
   - Restrictions: Can only cancel BOOKED status
   - Effect: Immediately changes status to CANCELLED

4. **View Patient Profile**
   - Display your profile information
   - Shows: Patient ID, Name, Email, Phone, Blood Type, Medical History
   - Read-only: Use other options to edit

5. **Update Medical History**
   - Add or update your medical history
   - Input: Medical conditions, allergies, previous treatment
   - Stored: Associated with your profile

6. **Change Password**
   - Update your login password
   - Security: Current password required
   - Confirmation: Type new password twice

7. **Change Email**
   - Update your email address
   - Verification: Password confirmation needed
   - Uniqueness: Email must be new

8. **Logout**
   - Exit patient menu
   - Return to main menu

#### Typical Patient Workflow:
1. Register and create patient account
2. Login to system
3. Search for doctors by name or specialization
4. Book appointment with selected doctor
5. View your booked appointments
6. Cancel if needed (before completion)
7. Update personal health information

---

## Common Tasks & Examples

### Example 1: Doctor Creating a Schedule
```
Login as Doctor
Select: "Add Schedule"
Start Date/Time: 2024-12-25 09:00
End Date/Time: 2024-12-25 17:00
Room Number: A101
Max Appointments: 20
Result: Schedule created (SCH1) with 20 available slots
```

### Example 2: Patient Booking Appointment
```
Login as Patient
Select: "Search and Book Appointment"
Search Type: By Specialization
Specialization: Cardiology
Result: List of cardiologists displayed
Select Doctor: 1 (First doctor)
View Schedules: Select SCH1
Result: Appointment created (APT1) with Queue #1
```

### Example 3: Admin Viewing System Report
```
Login as Admin
Select: "Generate Reports"
Report Type: Detailed Statistics Report
Result: 
  - Total Users: 5 (1 Admin, 2 Doctors, 2 Patients)
  - Total Schedules: 3
  - Total Appointments: 4
  - Average Appointments per Schedule: 1.33
  - Generated Timestamp
```

### Example 4: Doctor Updating Appointment
```
Login as Doctor
Select: "View My Appointments"
View: List of appointments
Select: "Update Appointment Status"
Appointment ID: APT1
Action: Mark as COMPLETED
Add Notes: "Patient examined, prescribed antibiotics"
Result: Appointment status changed, notes saved
```

---

## Data Entry Guidelines

### Date/Time Format
- **Format**: `yyyy-MM-dd HH:mm`
- **Valid Examples**:
  - `2024-12-25 14:30` (Dec 25, 2:30 PM)
  - `2024-07-14 09:00` (Jul 14, 9:00 AM)
  - `2024-01-01 00:00` (Jan 1, Midnight)
- **Invalid Examples**: 
  - `12/25/2024 2:30 PM` ❌
  - `2024-12-25` ❌ (missing time)
  - `14:30` ❌ (missing date)

### Email Format
- Standard email format required
- Must be unique across system
- Examples: `doctor1@hospital.com`, `patient.john@email.com`

### Phone Number
- Any format acceptable (no validation)
- Examples: `555-1234`, `+1-555-1234`, `5551234567`

### Room Number
- Alphanumeric (any combination)
- Examples: `A101`, `Room-5`, `OT2`, `101B`

---

## ID Reference

### ID Formats and Ranges

| Entity Type | Format | Example | Counter | Start |
|------------|--------|---------|---------|-------|
| Admin | ADMn | ADM1, ADM2 | Incremental | 1 |
| Doctor | DOCn | DOC1, DOC2 | Incremental | 1 |
| Patient | PATn | PAT1, PAT2 | Incremental | 1 |
| Schedule | SCHn | SCH1, SCH2 | Incremental | 1 |
| Appointment | APTn | APT1, APT2 | Incremental | 1 |

---

## Appointment Status Lifecycle

```
BOOKED (Initial)
    ├─→ COMPLETED (Doctor completes visit)
    └─→ CANCELLED (Patient or Doctor cancels)
```

### Status Definitions:
- **BOOKED**: Appointment is scheduled and awaiting doctor visit
- **COMPLETED**: Doctor has seen patient and completed consultation
- **CANCELLED**: Appointment has been cancelled and will not occur

---

## Troubleshooting

### Issue: "Email already registered"
- **Cause**: Email already exists in system
- **Solution**: Use different email or login with existing account

### Issue: "User not found" during login
- **Cause**: Email doesn't exist or typo in email
- **Solution**: Check spelling or register new account

### Issue: "Invalid date/time format"
- **Cause**: Date format doesn't match `yyyy-MM-dd HH:mm`
- **Solution**: Use correct format (e.g., 2024-12-25 14:30)

### Issue: "End time must be after start time"
- **Cause**: Schedule end time is not after start time
- **Solution**: Ensure end time is later than start time

### Issue: "No available slots"
- **Cause**: All appointment slots filled for that schedule
- **Solution**: Check another schedule or ask doctor to add more slots

### Issue: "Cannot cancel non-BOOKED appointment"
- **Cause**: Appointment is already COMPLETED or CANCELLED
- **Solution**: Cannot modify past appointments

### Issue: "Access denied for this appointment"
- **Cause**: Trying to access appointment not belonging to you
- **Solution**: Can only modify your own appointments/schedules

---

## Tips & Best Practices

1. **Keep Credentials Safe**: Remember your password; no password recovery system
2. **Update Medical Info**: Keep medical history current for better care
3. **Plan Schedules**: Add doctor schedules well in advance
4. **Book Early**: Book appointments early to get preferred time slots
5. **Update Appointment Status**: Doctors should update status promptly
6. **Generate Reports**: Admins should regularly check system statistics
7. **Use Descriptive Notes**: Add detailed notes for future reference

---

## Data Persistence

⚠️ **Important**: All data is stored in memory only
- Data is lost when you exit the application
- No backup or recovery available
- For production use, database integration is recommended

---

## Getting Help

For issues or more information:
1. Refer to README.md for system architecture
2. Check application error messages
3. Review this guide's troubleshooting section
4. Contact system administrator

---

**Version**: 1.0  
**Last Updated**: July 2024
