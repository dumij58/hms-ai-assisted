# HMS Quick Reference Card

## 🚀 Quick Start

```bash
cd src
javac *.java        # Compile
java Main # Run
```

## 🔑 Default Credentials

**Admin Account**
- Username: `admin`
- Password: `admin123`

## 📊 Main Menu Options

```
1. Login              - Enter system with credentials
2. Register Patient   - Create new patient account
3. Register Doctor    - Create new doctor account
4. View Report        - See system statistics
5. Exit              - Close application
```

## 👨‍💼 ADMIN MENU

| # | Option | Function |
|---|--------|----------|
| 1 | View All Users | List all registered users |
| 2 | Delete User | Remove user by ID |
| 3 | Manage Schedules | View/delete/deactivate schedules |
| 4 | View All Appointments | List all system appointments |
| 5 | Generate Reports | Generate statistics reports |
| 6 | Change Password | Update admin password |
| 7 | Change Email | Update admin email |
| 8 | Logout | Exit to main menu |

**Reports Available:**
- Basic Statistics
- Detailed Statistics (with averages)
- User Type Breakdown (percentages)

## 👨‍⚕️ DOCTOR MENU

| # | Option | Function |
|---|--------|----------|
| 1 | Add Schedule | Create new availability slot |
| 2 | View My Schedules | See all your schedules |
| 3 | View My Appointments | See patients booked with you |
| 4 | Update Appointment Status | Mark as COMPLETED/CANCELLED or add notes |
| 5 | View Doctor Profile | Display your profile info |
| 6 | Change Password | Update your password |
| 7 | Change Email | Update your email |
| 8 | Logout | Exit to main menu |

**Schedule Details Required:**
- Start Date/Time: `yyyy-MM-dd HH:mm`
- End Date/Time: `yyyy-MM-dd HH:mm`
- Room Number: e.g., `A101`, `Room 5`
- Max Appointments: e.g., `20`

## 👤 PATIENT MENU

| # | Option | Function |
|---|--------|----------|
| 1 | Search & Book Appointment | Find doctor and book slot |
| 2 | View My Appointments | See your booked appointments |
| 3 | Cancel Appointment | Cancel a BOOKED appointment |
| 4 | View Patient Profile | Display your profile info |
| 5 | Update Medical History | Add/update health info |
| 6 | Change Password | Update your password |
| 7 | Change Email | Update your email |
| 8 | Logout | Exit to main menu |

**Search Options:**
1. By Doctor Name
2. By Specialization

## 📋 Registration Forms

### Patient Registration
```
Username:      (Unique username)
Full Name:     (Full name)
Email:         (Email address)
Phone:         (Phone number)
Password:      (Secure password)
Blood Type:    (Optional, e.g., O+, B-)
```

### Doctor Registration
```
Username:      (Unique username)
Full Name:     (Full name)
Email:         (Email address)
Phone:         (Phone number)
Password:      (Secure password)
Specialization: (e.g., Cardiology, Dermatology)
License Number: (Medical license number)
```

## 🆔 ID Format Reference

| Entity | Format | Example |
|--------|--------|---------|
| Admin | ADMn | ADM1, ADM2 |
| Doctor | DOCn | DOC1, DOC2 |
| Patient | PATn | PAT1, PAT2 |
| Schedule | SCHn | SCH1, SCH2 |
| Appointment | APTn | APT1, APT2 |

## 📅 Date/Time Format

**Format**: `yyyy-MM-dd HH:mm`

**Examples:**
- 2024-12-25 14:30 (Dec 25, 2:30 PM)
- 2024-07-14 09:00 (Jul 14, 9:00 AM)
- 2024-01-01 00:00 (Jan 1, Midnight)

## ✅ Appointment Status

| Status | Description | Who Can Set |
|--------|-------------|------------|
| BOOKED | Newly created appointment | System |
| COMPLETED | Doctor saw patient | Doctor |
| CANCELLED | Appointment cancelled | Patient or Doctor |

## 🔄 Typical Workflows

### Patient Booking Workflow
```
1. Login as Patient
2. Search and Book Appointment
3. Select search type (by name or specialization)
4. Select doctor from results
5. Select available schedule
6. Appointment booked with queue number
```

### Doctor Administration Workflow
```
1. Login as Doctor
2. Add Schedule
3. Enter date/time/room/capacity
4. Patients book appointments
5. View My Appointments
6. Update Appointment Status
7. Add consultation notes
```

### Admin Management Workflow
```
1. Login as Admin
2. View All Users
3. Manage Schedules
4. Generate Reports
5. View system statistics
6. Delete users if needed
```

## ⚠️ Common Errors & Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| Email already registered | Email exists | Use different email or login |
| Invalid date format | Wrong format | Use `yyyy-MM-dd HH:mm` |
| No available slots | Schedule full | Book another schedule |
| User not found | Invalid email/password | Check credentials |
| End time before start | Logic error | Set end time after start |
| Access denied | Wrong role | Only your own appointments |

## 🔐 Password Rules

- No length requirement
- No complexity requirement
- Case-sensitive
- Cannot be empty
- Must match when confirming

## 🎯 Permission Matrix

```
        View All | Delete | Create | Update Own | View Own
Admin     ✓        ✓       ✗        ✓           N/A
Doctor    ✗        ✗       ✓        ✓           ✓
Patient   ✗        ✗       ✗        ✗           ✓
```

## 📊 Report Examples

### Basic Report Shows:
- Total Users
- Admins
- Doctors  
- Patients
- Total Schedules
- Total Appointments

### Detailed Report Includes:
- All basic statistics
- Average appointments per schedule
- Generation timestamp
- Total user count

### User Breakdown Shows:
- Admin percentage
- Doctor percentage
- Patient percentage

## 🔢 Queue System

**How It Works:**
```
Schedule Max Appointments: 20
Available Slots: 20 - Current Queue

Booking Sequence:
  1st Appointment → Queue #1
  2nd Appointment → Queue #2
  ...
  20th Appointment → Queue #20
  21st Attempt → "No available slots"
```

## 💾 Data Persistence

⚠️ **Important**: All data is lost when you exit the application!
- No database used
- All data in memory
- No save/load functionality

## 🔍 Search Features

### Doctor Search (Patient)
- **By Name**: Partial match (case-insensitive)
  - Input: "John" matches "Dr. John Smith"
- **By Specialization**: Partial match (case-insensitive)
  - Input: "Card" matches "Cardiology"

## 📞 Contact Information Fields

- **Email**: Unique identifier, used for login
- **Phone**: For appointment reminders (no validation)
- **Name**: Full name display

## 🎓 Medical Information (Patient)

- **Blood Type**: Optional, e.g., O+, B-, AB
- **Medical History**: User-provided text field

## 🏥 Doctor Information

- **Specialization**: Medical specialty (e.g., Surgery, Pediatrics)
- **License Number**: Medical license identifier

## 📈 Scalability Notes

**Current System Capacity**
- Designed for testing/demonstration
- In-memory storage (depends on available RAM)
- Linear search complexity
- Single-threaded

**For Large-Scale Use**
- Implement database (MySQL, PostgreSQL)
- Add indexing for searches
- Use REST API for multi-client access
- Implement caching layer
- Add job queues for async tasks

## ✨ Best Practices

1. **Admin First**: Always login as admin first to check system
2. **Create Schedules**: Doctors should create schedules before patients book
3. **Update Status**: Doctors should update appointment status promptly
4. **Change Credentials**: Change default password after first login
5. **View Reports**: Admins should regularly monitor system statistics
6. **Backup Data**: Export or document important information (data is ephemeral)

## 🐛 Debugging Tips

- Check email/password spelling for login errors
- Ensure date format is exactly `yyyy-MM-dd HH:mm`
- End time must be after start time for schedules
- Can only access/modify your own appointments
- Admin is the only user created by default

## 📚 Additional Resources

- **README.md**: Full feature list and specifications
- **USER_GUIDE.md**: Detailed workflows and examples
- **IMPLEMENTATION_GUIDE.md**: Technical architecture details

---

**Last Updated**: July 2024  
**HMS Version**: 1.0
