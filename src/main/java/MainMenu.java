import adapter.*;
import builder.Student;
import facade.RegistrationFacade;
import factory.*;
import singleton.CollegeConfigSingleton;
import payment.*;
import payment.impl.*;
import observer.*;
import observer.impl.*;
import command.*;
import command.impl.*;
import state.*;
import state.impl.*;
import proxy.*;
import decorator.*;
import service.*;

/**
 * MainMenu - Entry point for the Student Admission System
 */
public class MainMenu {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════════════");
        System.out.println("     🎓 STUDENT ADMISSION & ACADEMIC MANAGEMENT SYSTEM");
        System.out.println("     📚 Complete Implementation of Design Patterns");
        System.out.println("═══════════════════════════════════════════════════════════════════\n");

        // ============================================
        // SINGLETON PATTERN
        // ============================================
        System.out.println("📌 1. SINGLETON PATTERN - College Configuration");
        System.out.println("─────────────────────────────────────────────────");
        CollegeConfigSingleton config = CollegeConfigSingleton.getInstance();
        System.out.println("🏛️ College Name: " + config.getCollegeName());
        System.out.println("📅 Academic Year: " + config.getAcademicYear());
        System.out.println("📊 System Version: " + config.getSystemVersion());
        System.out.println("📝 Admission Status: " + (config.isAdmissionOpen() ? "OPEN ✅" : "CLOSED ❌"));
        System.out.println();

        // ============================================
        // BUILDER PATTERN
        // ============================================
        System.out.println("📌 2. BUILDER PATTERN - Student Creation");
        System.out.println("─────────────────────────────────────────────────");
        Student student = new Student.StudentBuilder()
                .setStudentId(1001)
                .setName("John Doe")
                .setEmail("john.doe@example.com")
                .setPhoneNumber("9876543210")
                .setDepartment("Computer Science")
                .setSemester(1)
                .setAddress("123 Main Street")
                .setGuardianName("Jane Doe")
                .setAdmissionDate("2026-01-15")
                .setGpa(3.8)
                .build();
        System.out.println("✅ Student Created:");
        System.out.println("   Name: " + student.getName());
        System.out.println("   ID: " + student.getStudentId());
        System.out.println("   Department: " + student.getDepartment());
        System.out.println("   GPA: " + student.getGpa());
        System.out.println();

        // ============================================
        // STRATEGY PATTERN - Payment
        // ============================================
        System.out.println("📌 3. STRATEGY PATTERN - Fee Payment");
        System.out.println("─────────────────────────────────────────────────");
        StudentFeePaymentService feeService = new StudentFeePaymentService();
        feeService.payFee("STU001", 50000.0, "KHALTI");
        System.out.println();

        // ============================================
        // OBSERVER PATTERN
        // ============================================
        System.out.println("📌 4. OBSERVER PATTERN - Result Notification");
        System.out.println("─────────────────────────────────────────────────");
        ResultPublisher publisher = new ResultPublisher();
        publisher.attach(new StudentObserver("STU001", "John Doe"));
        publisher.attach(new ParentObserver("PAR001", "Mr. Smith", "John Doe"));
        publisher.attach(new DepartmentObserver("DEPT001", "Computer Science"));
        publisher.publishResult("Computer Science", "All students passed!");
        System.out.println();

        // ============================================
        // COMMAND PATTERN
        // ============================================
        System.out.println("📌 5. COMMAND PATTERN - Service Requests");
        System.out.println("─────────────────────────────────────────────────");
        ServiceRequestInvoker invoker = new ServiceRequestInvoker();
        invoker.submitRequest(new TranscriptRequest("STU001", "John Doe"));
        invoker.submitRequest(new CertificateRequest("STU001", "John Doe"));
        invoker.showHistory();
        System.out.println();

        // ============================================
        // STATE PATTERN
        // ============================================
        System.out.println("📌 6. STATE PATTERN - Admission Status");
        System.out.println("─────────────────────────────────────────────────");
        AdmissionContext admission = new AdmissionContext("STU001", "John Doe");
        admission.process();  // Submitted -> Verified
        admission.process();  // Verified -> Approved
        admission.process();  // Approved -> Enrolled
        System.out.println();

        // ============================================
        // ADAPTER PATTERN
        // ============================================
        System.out.println("📌 7. ADAPTER PATTERN - Legacy Email");
        System.out.println("─────────────────────────────────────────────────");
        INotificationService emailAdapter = new EmailAdapter();
        NotificationService notificationService = new NotificationService(emailAdapter);
        notificationService.sendWelcomeMessage("John Doe", "STU001", "Academic College");
        System.out.println();

        // ============================================
        // PROXY PATTERN
        // ============================================
        System.out.println("📌 8. PROXY PATTERN - Access Control");
        System.out.println("─────────────────────────────────────────────────");
        User admin = new User("admin", "ADMIN");
        User studentUser = new User("student", "STUDENT");
        StudentRecordProxy adminProxy = new StudentRecordProxy(admin);
        StudentRecordProxy studentProxy = new StudentRecordProxy(studentUser);

        System.out.println("Admin Access:");
        System.out.println("   " + adminProxy.getMarks("STU001"));
        System.out.println("\nStudent Access:");
        try {
            System.out.println("   " + studentProxy.getMarks("STU001"));
        } catch (SecurityException e) {
            System.out.println("   ❌ " + e.getMessage());
        }
        System.out.println();

        // ============================================
        // DECORATOR PATTERN
        // ============================================
        System.out.println("📌 9. DECORATOR PATTERN - Reports");
        System.out.println("─────────────────────────────────────────────────");
        Report basicReport = new BasicReport("STU001", "John Doe");
        Report pdfReport = new PDFReportDecorator(basicReport);
        Report fullReport = new SignatureReportDecorator(
                new WatermarkReportDecorator(
                        new PDFReportDecorator(basicReport),
                        "CONFIDENTIAL"
                ),
                "Dr. Principal"
        );
        System.out.println("Basic Report:");
        System.out.println(basicReport.generate());
        System.out.println("\nFull Report (PDF + Watermark + Signature):");
        System.out.println(fullReport.generate());

        System.out.println("\n═══════════════════════════════════════════════════════════════════");
        System.out.println("  ✅ ALL DESIGN PATTERNS IMPLEMENTED SUCCESSFULLY!");
        System.out.println("  🎓 CREATIONAL  │  STRUCTURAL  │  BEHAVIORAL");
        System.out.println("  ─────────────────────────────────────────────────────────────────");
        System.out.println("  ✅ Singleton  │  ✅ Adapter   │  ✅ Strategy");
        System.out.println("  ✅ Builder    │  ✅ Facade    │  ✅ Observer");
        System.out.println("  ✅ Factory    │  ✅ Proxy     │  ✅ Command");
        System.out.println("                │  ✅ Decorator │  ✅ State");
        System.out.println("═══════════════════════════════════════════════════════════════════");
    }
}