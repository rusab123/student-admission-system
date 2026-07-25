package admission;

import builder.Student;
import singleton.CollegeConfigSingleton;

/**
 * AdmissionResult - Contains the result of student admission process
 * This demonstrates integration of Singleton and Builder patterns
 */
public class AdmissionResult {
    private final Student student;
    private final CollegeConfigSingleton collegeConfig;
    private final String admissionStatus;
    private final String notificationType;
    private final String message;

    private AdmissionResult(AdmissionResultBuilder builder) {
        this.student = builder.student;
        this.collegeConfig = builder.collegeConfig;
        this.admissionStatus = builder.admissionStatus;
        this.notificationType = builder.notificationType;
        this.message = builder.message;
    }

    public Student getStudent() { return student; }
    public CollegeConfigSingleton getCollegeConfig() { return collegeConfig; }
    public String getAdmissionStatus() { return admissionStatus; }
    public String getNotificationType() { return notificationType; }
    public String getMessage() { return message; }

    public void displayResult() {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("           🎓 ADMISSION RESULT                             ");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("College: " + collegeConfig.getCollegeName());
        System.out.println("System Version: " + collegeConfig.getSystemVersion());
        System.out.println("Status: " + admissionStatus);
        System.out.println("─────────────────────────────────────────────────────────");
        System.out.println("Student Details:");
        System.out.println("  ID: " + student.getStudentId());
        System.out.println("  Name: " + student.getName());
        System.out.println("  Department: " + student.getDepartment());
        System.out.println("  Semester: " + student.getSemester());
        System.out.println("  Email: " + student.getEmail());
        System.out.println("  Phone: " + student.getPhoneNumber());
        System.out.println("  Admission Date: " + student.getAdmissionDate());
        System.out.println("─────────────────────────────────────────────────────────");
        System.out.println("Notification: " + notificationType);
        System.out.println("Message: " + message);
        System.out.println("═══════════════════════════════════════════════════════════");
    }

    public static class AdmissionResultBuilder {
        private Student student;
        private CollegeConfigSingleton collegeConfig;
        private String admissionStatus;
        private String notificationType;
        private String message;

        public AdmissionResultBuilder setStudent(Student student) {
            this.student = student;
            return this;
        }

        public AdmissionResultBuilder setCollegeConfig(CollegeConfigSingleton collegeConfig) {
            this.collegeConfig = collegeConfig;
            return this;
        }

        public AdmissionResultBuilder setAdmissionStatus(String admissionStatus) {
            this.admissionStatus = admissionStatus;
            return this;
        }

        public AdmissionResultBuilder setNotificationType(String notificationType) {
            this.notificationType = notificationType;
            return this;
        }

        public AdmissionResultBuilder setMessage(String message) {
            this.message = message;
            return this;
        }

        public AdmissionResult build() {
            if (student == null) {
                throw new IllegalArgumentException("Student cannot be null");
            }
            if (collegeConfig == null) {
                throw new IllegalArgumentException("College config cannot be null");
            }
            if (admissionStatus == null || admissionStatus.trim().isEmpty()) {
                admissionStatus = "ADMITTED";
            }
            if (notificationType == null || notificationType.trim().isEmpty()) {
                notificationType = "EMAIL";
            }
            return new AdmissionResult(this);
        }
    }
}