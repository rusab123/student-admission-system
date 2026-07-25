package facade;

import builder.Student;

/**
 * FacadeDemo - Demonstrates the Facade Pattern
 *
 * Facade Pattern Benefits:
 * 1. Simplifies complex subsystem
 * 2. Decouples client from subsystem components
 * 3. Reduces learning curve
 * 4. Improves code readability
 */
public class FacadeDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("           FACADE PATTERN - REGISTRATION SYSTEM           ");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n📋 Without Facade: Client must know about:");
        System.out.println("   - CollegeConfigSingleton");
        System.out.println("   - Student.StudentBuilder");
        System.out.println("   - NotificationFactory");
        System.out.println("   - EmailAdapter");
        System.out.println("   - NotificationService");
        System.out.println("   - And more...");
        System.out.println("   ❌ Complex and hard to use!");

        System.out.println("\n📋 With Facade: Client only needs to call:");
        System.out.println("   registrationFacade.registerStudent()");
        System.out.println("   ✅ Simple and easy to use!");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Create Facade
        RegistrationFacade facade = new RegistrationFacade();

        // Check if registration is open
        if (!facade.isRegistrationOpen()) {
            System.out.println("⚠️ Registration is currently closed!");
            return;
        }

        // Register a student using Facade (simple)
        System.out.println("\n🟢 REGISTERING STUDENT USING FACADE:");
        Student student1 = facade.registerStudent(
                "Ram Sharma",
                "ram.sharma@email.com",
                "9800000000",
                "Computer Science",
                1,
                "Kathmandu, Nepal",
                "Hari Sharma"
        );

        // Register another student
        System.out.println("\n🟢 REGISTERING SECOND STUDENT:");
        Student student2 = facade.registerStudent(
                "Sita Gautam",
                "sita.gautam@email.com",
                "9812345678",
                "Business Administration",
                1,
                "Pokhara, Nepal",
                "Gita Gautam"
        );

        // ============ BENEFITS SUMMARY ============
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("✅ BENEFITS OF FACADE PATTERN");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  1. Simplifies complex subsystem");
        System.out.println("  2. Decouples client from subsystem components");
        System.out.println("  3. Reduces learning curve for developers");
        System.out.println("  4. Improves code readability and maintainability");
        System.out.println("  5. Centralizes changes (single point of modification)");
        System.out.println("  6. Provides a clear entry point to the subsystem");
        System.out.println("  7. Makes the system easier to test");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}