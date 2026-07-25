package proxy;

/**
 * ProxyDemo - Demonstrates the Proxy Pattern
 */
public class ProxyDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════");
        System.out.println("  PROXY PATTERN DEMO");
        System.out.println("═══════════════════════════════════════════\n");

        // Create users with different roles
        User admin = new User("admin", "ADMIN");
        User student = new User("student", "STUDENT");
        User guest = new User("guest", "GUEST");

        // Create proxies with users
        StudentRecordProxy adminProxy = new StudentRecordProxy(admin);
        StudentRecordProxy studentProxy = new StudentRecordProxy(student);
        StudentRecordProxy guestProxy = new StudentRecordProxy(guest);

        System.out.println("🔑 Access Control Test:");
        System.out.println("─────────────────────────────────────────────────");

        // Admin Access - Allowed
        System.out.println("\n👤 Admin Access:");
        try {
            System.out.println("   📊 Marks: " + adminProxy.getMarks("STU001"));
        } catch (SecurityException e) {
            System.out.println("   ❌ " + e.getMessage());
        }
        System.out.println("   📋 Info: " + adminProxy.getStudentInfo("STU001"));
        System.out.println("   📈 Attendance: " + adminProxy.getAttendance("STU001"));

        // Student Access - Limited
        System.out.println("\n👤 Student Access:");
        System.out.println("   📋 Info: " + studentProxy.getStudentInfo("STU002"));
        try {
            System.out.println("   📊 Marks: " + studentProxy.getMarks("STU002"));
        } catch (SecurityException e) {
            System.out.println("   ❌ " + e.getMessage());
        }
        try {
            System.out.println("   📈 Attendance: " + studentProxy.getAttendance("STU002"));
        } catch (SecurityException e) {
            System.out.println("   ❌ " + e.getMessage());
        }

        // Guest Access - Denied
        System.out.println("\n👤 Guest Access:");
        try {
            System.out.println("   📋 Info: " + guestProxy.getStudentInfo("STU003"));
        } catch (SecurityException e) {
            System.out.println("   ❌ " + e.getMessage());
        }
        try {
            System.out.println("   📊 Marks: " + guestProxy.getMarks("STU003"));
        } catch (SecurityException e) {
            System.out.println("   ❌ " + e.getMessage());
        }

        System.out.println("\n═══════════════════════════════════════════");
        System.out.println("  ✅ PROXY PATTERN DEMONSTRATED");
        System.out.println("═══════════════════════════════════════════");
    }
}