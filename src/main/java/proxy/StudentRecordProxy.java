package proxy;

/**
 * StudentRecordProxy - Proxy in Proxy Pattern
 * Controls access to student records based on user role
 */
public class StudentRecordProxy implements StudentRecord {

    private StudentRecord realRecord;
    private User currentUser;

    // ✅ Constructor requires a User parameter
    public StudentRecordProxy(User currentUser) {
        this.currentUser = currentUser;
        this.realRecord = new StudentRecordImpl();
    }

    @Override
    public String getMarks(String studentId) {
        System.out.println("🔒 [Proxy] Access check for user: " + currentUser.getUsername() +
                " (Role: " + currentUser.getRole() + ")");

        if (currentUser.isAdmin()) {
            System.out.println("   ✅ Access granted");
            return realRecord.getMarks(studentId);
        } else {
            System.out.println("   ❌ Access denied");
            throw new SecurityException("Access denied. Only Admin can view marks.");
        }
    }

    @Override
    public String getStudentInfo(String studentId) {
        System.out.println("🔒 [Proxy] Access check for user: " + currentUser.getUsername() +
                " (Role: " + currentUser.getRole() + ")");

        if (currentUser.isAdmin() || currentUser.isStudent()) {
            System.out.println("   ✅ Access granted");
            return realRecord.getStudentInfo(studentId);
        } else {
            System.out.println("   ❌ Access denied");
            throw new SecurityException("Access denied. Only Admin and Students can view student info.");
        }
    }

    @Override
    public String getAttendance(String studentId) {
        System.out.println("🔒 [Proxy] Access check for user: " + currentUser.getUsername() +
                " (Role: " + currentUser.getRole() + ")");

        if (currentUser.isAdmin()) {
            System.out.println("   ✅ Access granted");
            return realRecord.getAttendance(studentId);
        } else {
            System.out.println("   ❌ Access denied");
            throw new SecurityException("Access denied. Only Admin can view attendance.");
        }
    }
}