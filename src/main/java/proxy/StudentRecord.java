package proxy;

/**
 * StudentRecord Interface - Subject in Proxy Pattern
 */
public interface StudentRecord {
    String getMarks(String studentId);
    String getStudentInfo(String studentId);
    String getAttendance(String studentId);
}