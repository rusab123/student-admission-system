package decorator;

public class BasicReport implements Report {
    private String studentId;
    private String studentName;

    public BasicReport(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    @Override
    public String generate() {
        return "📋 STUDENT REPORT\n" +
                "   Student: " + studentName + " (" + studentId + ")\n" +
                "   Academic Year: 2026\n" +
                "   Status: Active";
    }
}