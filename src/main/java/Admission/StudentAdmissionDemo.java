package Admission;

import Admission.AdmissionService;
import factory.NotificationFactory;

/**
 * StudentAdmissionDemo - Demonstrates the integrated admission workflow
 *
 * This demo shows how all three patterns work together:
 * 1. Singleton - College configuration loaded once
 * 2. Builder - Student profile created with fluent interface
 * 3. Factory - Notification created based on type
 */
public class StudentAdmissionDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("     🎓 PCPS COLLEGE - STUDENT ADMISSION SYSTEM           ");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("📌 This system integrates 3 Creational Design Patterns:");
        System.out.println("   1. 🔒 Singleton Pattern - College Configuration");
        System.out.println("   2. 🏗️  Builder Pattern - Student Profile");
        System.out.println("   3. 🏭  Factory Method Pattern - Notification System");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Create Admission Service (uses Singleton internally)
        AdmissionService service = new AdmissionService();

        // Display supported notification types (Factory Pattern)
        System.out.println("\n📢 Supported Notification Types:");
        for (String type : NotificationFactory.getSupportedTypes()) {
            System.out.println("   ✅ " + type);
        }

        // ============ ADMISSION 1: Email Notification ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📝 ADMISSION CASE 1: New Student with EMAIL Notification");
        System.out.println("=".repeat(60));

        admission.AdmissionResult result1 = service.admitStudent(
                "Ram Sharma",
                "ram.sharma@email.com",
                "9800000000",
                "Computer Science",
                1,
                "Kathmandu, Nepal",
                "Hari Sharma",
                "EMAIL"
        );
        result1.displayResult();

        // ============ ADMISSION 2: SMS Notification ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📝 ADMISSION CASE 2: New Student with SMS Notification");
        System.out.println("=".repeat(60));

        admission.AdmissionResult result2 = service.admitStudent(
                "Sita Gautam",
                "sita.gautam@email.com",
                "9812345678",
                "Business Administration",
                1,
                "Pokhara, Nepal",
                "Gita Gautam",
                "SMS"
        );
        result2.displayResult();

        // ============ ADMISSION 3: Push Notification ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📝 ADMISSION CASE 3: New Student with PUSH Notification");
        System.out.println("=".repeat(60));

        admission.AdmissionResult result3 = service.admitStudent(
                "Krishna Thapa",
                "krishna.thapa@email.com",
                "9823456789",
                "Information Technology",
                1,
                "Lalitpur, Nepal",
                "Maya Thapa",
                "PUSH"
        );
        result3.displayResult();

        // ============ Show Pattern Integration Summary ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("📊 PATTERN INTEGRATION SUMMARY");
        System.out.println("=".repeat(60));

        // FIXED: Using string concatenation instead of text block
        System.out.println("✅ 3 Creational Design Patterns Integrated Successfully:");
        System.out.println();
        System.out.println("1. 🔒 SINGLETON PATTERN");
        System.out.println("   - CollegeConfigSingleton manages college configuration");
        System.out.println("   - Single instance shared across the application");
        System.out.println("   - Used in: AdmissionService, AdmissionResult");
        System.out.println();
        System.out.println("2. 🏗️  BUILDER PATTERN");
        System.out.println("   - Student.StudentBuilder creates complex student objects");
        System.out.println("   - Fluent interface with method chaining");
        System.out.println("   - Built-in validation");
        System.out.println("   - Used in: AdmissionService.admitStudent()");
        System.out.println();
        System.out.println("3. 🏭  FACTORY METHOD PATTERN");
        System.out.println("   - NotificationFactory creates different notification types");
        System.out.println("   - Encapsulates object creation logic");
        System.out.println("   - Easy to extend with new notification types");
        System.out.println("   - Used in: AdmissionService.admitStudent()");
        System.out.println();
        System.out.println("🔄 Collaboration Flow:");
        System.out.println("1. AdmissionService loads CollegeConfig (Singleton)");
        System.out.println("2. Student profile is built (Builder)");
        System.out.println("3. Welcome notification is created (Factory)");
        System.out.println("4. Result is displayed with all information");

        System.out.println("=".repeat(60));
        System.out.println("🎉 Student Admission System Demo Completed Successfully!");
        System.out.println("=".repeat(60));
    }
}