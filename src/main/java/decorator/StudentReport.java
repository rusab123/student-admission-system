package decorator;

/**
 * StudentReport - Concrete Component in Decorator Pattern
 * This is a CLASS, not an interface
 */
public class StudentReport implements Report {
    private String studentId;
    private String studentName;
    private String department;
    private String semester;

    public StudentReport(String studentId, String studentName, String department, String semester) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
    }

    @Override
    public String generate() {
        return "📋 STUDENT REPORT\n" +
                "   Student: " + studentName + " (" + studentId + ")\n" +
                "   Department: " + department + "\n" +
                "   Semester: " + semester + "\n" +
                "   Status: Active";
    }
}