package Admission;

import builder.Student;
import factory.Notification;
import factory.NotificationFactory;
import singleton.CollegeConfigSingleton;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * AdmissionService - Main service that integrates all three patterns
 *
 * Pattern Integration:
 * 1. Singleton: CollegeConfigSingleton - Gets college configuration
 * 2. Builder: Student.StudentBuilder - Creates student profile
 * 3. Factory: NotificationFactory - Creates notification
 */
public class AdmissionService {

    private static int studentIdCounter = 1000;
    private final CollegeConfigSingleton collegeConfig;

    public AdmissionService() {
        // Singleton Pattern in action
        this.collegeConfig = CollegeConfigSingleton.getInstance();
        System.out.println("🏛️ Admission Service Initialized");
        System.out.println("   College: " + collegeConfig.getCollegeName());
        System.out.println("   Version: " + collegeConfig.getSystemVersion());
        System.out.println("   Admission Period: " + collegeConfig.getAdmissionStartDate() +
                " to " + collegeConfig.getAdmissionEndDate());
    }

    /**
     * Process student admission - Integrates all three patterns
     */
    public admission.AdmissionResult admitStudent(
            String name,
            String email,
            String phoneNumber,
            String department,
            int semester,
            String address,
            String guardianName,
            String notificationType) {

        System.out.println("\n📋 Processing Admission Request");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Step 1: Generate Student ID
        int studentId = generateStudentId();
        String admissionDate = getCurrentDate();

        // Step 2: Create Student Profile using BUILDER PATTERN
        System.out.println("📝 Creating Student Profile...");
        Student student = new Student.StudentBuilder()
                .setStudentId(studentId)
                .setName(name)
                .setEmail(email)
                .setPhoneNumber(phoneNumber)
                .setDepartment(department)
                .setSemester(semester)
                .setAddress(address)
                .setGuardianName(guardianName)
                .setAdmissionDate(admissionDate)
                .build();
        System.out.println("✅ Student Profile Created: " + student.getName() +
                " (ID: " + student.getStudentId() + ")");

        // Step 3: Create Welcome Message using SINGLETON
        String welcomeMessage = createWelcomeMessage(student, collegeConfig);

        // Step 4: Send Notification using FACTORY PATTERN
        System.out.println("📨 Sending Welcome Notification...");
        Notification notification = NotificationFactory.createNotification(notificationType);
        notification.send(welcomeMessage);
        System.out.println("✅ Notification Sent via " + notificationType);

        // Step 5: Build and Return Result
        admission.AdmissionResult result = new admission.AdmissionResult.AdmissionResultBuilder()
                .setStudent(student)
                .setCollegeConfig(collegeConfig)
                .setAdmissionStatus("ADMITTED")
                .setNotificationType(notificationType)
                .setMessage(welcomeMessage)
                .build();

        System.out.println("✅ Admission Completed Successfully!");
        return result;
    }

    private String createWelcomeMessage(Student student, CollegeConfigSingleton config) {
        // FIXED: Using string concatenation instead of text block
        return "Dear " + student.getName() + ",\n\n" +
                "Welcome to " + config.getCollegeName() + "!\n" +
                "We are pleased to inform you that your admission has been confirmed.\n\n" +
                "📋 Your Details:\n" +
                "  • Student ID: " + student.getStudentId() + "\n" +
                "  • Department: " + student.getDepartment() + "\n" +
                "  • Semester: " + student.getSemester() + "\n" +
                "  • Admission Date: " + student.getAdmissionDate() + "\n\n" +
                "For any queries, please contact the admission office.\n" +
                "We wish you all the best for your academic journey!\n\n" +
                "Regards,\n" +
                config.getCollegeName() + " Admission Team";
    }

    private int generateStudentId() {
        return ++studentIdCounter;
    }

    private String getCurrentDate() {
        return LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public CollegeConfigSingleton getCollegeConfig() {
        return collegeConfig;
    }
}