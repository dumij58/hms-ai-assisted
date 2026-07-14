public class Admin extends User {
    private static int adminCount = 0;
    private String adminId;

    public Admin(String username, String name, String email, String phoneNumber, String password) {
        super(username, name, email, phoneNumber, password, "ADMIN");
        adminCount++;
        this.adminId = "ADM" + (adminCount);
        this.userId = this.adminId;
    }

    public static int getAdminCount() {
        return adminCount;
    }

    public static void resetAdminCount() {
        adminCount = 0;
    }

    public String getAdminId() {
        return adminId;
    }

    @Override
    public String toString() {
        return "Admin{" +
                "adminId='" + adminId + '\'' +
                ", username='" + username + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
