package facade;

import adapter.EmailAdapter;
import adapter.INotificationService;
import adapter.NotificationService;
import builder.Student;
import factory.Notification;
import factory.NotificationFactory;
import singleton.CollegeConfigSingleton;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * RegistrationFacade - Simplifies the complex registration process
 *
 * Facade Pattern Benefits:
 * 1. Provides a simplified interface to a complex subsystem
 * 2. Reduces dependencies between clients and subsystem components
 * 3. Makes the subsystem easier to use
 * 4. Decouples client from the subsystem
 */
public class RegistrationFacade {

    private CollegeConfigSingleton collegeConfig;
    private NotificationService notificationService;
    private static int studentIdCounter = 2000;

    public RegistrationFacade() {
        // Initialize all subsystems
        this.collegeConfig = CollegeConfigSingleton.getInstance();

        // Use Adapter for legacy email system
        INotificationService emailAdapter = new EmailAdapter();
        this.notificationService = new NotificationService(emailAdapter);

        System.out.println("🏛️ Registration Facade Initialized");
        System.out.println("   College: " + collegeConfig.getCollegeName());
        System.out.println("   System: " + collegeConfig.getSystemVersion());
    }

    /**
     * Simplified method to register a new student
     * This hides all the complexity from the client
     */
    public Student registerStudent(
            String name,
            String email,
            String phoneNumber,
            String department,
            int semester,
            String address,
            String guardianName) {

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("           📝 STUDENT REGISTRATION PROCESS                 ");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Step 1: Generate Student ID
        int studentId = generateStudentId();
        String admissionDate = getCurrentDate();

        // Step 2: Create Student Profile using Builder Pattern
        System.out.println("\n📋 Step 1: Creating Student Profile...");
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

        // Step 3: Send Welcome Notification using Factory Pattern + Adapter
        System.out.println("\n📨 Step 2: Sending Welcome Notification...");
        String welcomeMessage = createWelcomeMessage(student);

        // Send notification through adapter
        notificationService.send(welcomeMessage);
        System.out.println("✅ Welcome notification sent successfully!");

        // Step 4: Send Additional Notifications (SMS, Push) using Factory
        System.out.println("\n📱 Step 3: Sending Additional Notifications...");
        sendAdditionalNotifications(student);

        // Step 5: Log Registration
        System.out.println("\n📊 Step 4: Logging Registration...");
        logRegistration(student);

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("✅ STUDENT REGISTRATION COMPLETED SUCCESSFULLY!");
        System.out.println("═══════════════════════════════════════════════════════════");

        return student;
    }

    /**
     * Simplified method to get student details
     */
    public String getStudentDetails(int studentId) {
        // In a real system, this would fetch from database
        return "Student ID: " + studentId + " - Details retrieved from system";
    }

    /**
     * Simplified method to check registration status
     */
    public boolean isRegistrationOpen() {
        return collegeConfig.isAdmissionOpen();
    }

    private String createWelcomeMessage(Student student) {
        return "Dear " + student.getName() + ",\n\n" +
                "Welcome to " + collegeConfig.getCollegeName() + "!\n" +
                "Your registration has been successfully completed.\n\n" +
                "📋 Your Details:\n" +
                "  • Student ID: " + student.getStudentId() + "\n" +
                "  • Department: " + student.getDepartment() + "\n" +
                "  • Semester: " + student.getSemester() + "\n" +
                "  • Admission Date: " + student.getAdmissionDate() + "\n\n" +
                "For any queries, please contact the registration office.\n" +
                "We wish you all the best for your academic journey!\n\n" +
                "Regards,\n" +
                collegeConfig.getCollegeName() + " Registration Team";
    }

    private void sendAdditionalNotifications(Student student) {
        // Send SMS notification
        try {
            Notification sms = NotificationFactory.createNotification("SMS");
            sms.send("Dear " + student.getName() + ", your registration is confirmed. Student ID: " + student.getStudentId());
            System.out.println("✅ SMS notification sent");
        } catch (Exception e) {
            System.out.println("⚠️ SMS notification failed: " + e.getMessage());
        }

        // Send Push notification
        try {
            Notification push = NotificationFactory.createNotification("PUSH");
            push.send("🎉 Welcome " + student.getName() + "! Your student ID is " + student.getStudentId());
            System.out.println("✅ Push notification sent");
        } catch (Exception e) {
            System.out.println("⚠️ Push notification failed: " + e.getMessage());
        }
    }

    private void logRegistration(Student student) {
        System.out.println("  ✅ Registration logged in system");
        System.out.println("  📅 Date: " + getCurrentDate());
        System.out.println("  🆔 Student ID: " + student.getStudentId());
        System.out.println("  📧 Email: " + student.getEmail());
    }

    private int generateStudentId() {
        return ++studentIdCounter;
    }

    private String getCurrentDate() {
        return LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    /**
     * Get the notification service (for testing)
     */
    public NotificationService getNotificationService() {
        return notificationService;
    }
}