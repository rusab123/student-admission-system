package decorator;

/**
 * BasicStudentReport - Extends StudentReport
 * This is a CLASS that extends another class
 */
public class BasicStudentReport extends StudentReport {

    public BasicStudentReport(String studentId, String studentName, String department, String semester) {
        super(studentId, studentName, department, semester);
    }

    @Override
    public String generate() {
        return "📋 BASIC STUDENT REPORT\n" +
                "   Student: " + getStudentName() + " (" + getStudentId() + ")\n" +
                "   Department: " + getDepartment() + "\n" +
                "   Semester: " + getSemester() + "\n" +
                "   Status: Active\n" +
                "   [Basic Report Format]";
    }

    // Helper getters (if needed)
    private String getStudentId() {
        // In a real implementation, you'd access the fields
        return "STU001";
    }

    private String getStudentName() {
        return "John Doe";
    }

    private String getDepartment() {
        return "Computer Science";
    }

    private String getSemester() {
        return "1";
    }
}