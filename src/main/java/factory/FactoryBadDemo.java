package factory;

/**
 * FactoryBadDemo Class
 * Demonstrates the problems with the bad design using if-else statements.
 *
 * Problems demonstrated:
 * 1. Code duplication
 * 2. Hard to extend
 * 3. Mixed responsibilities
 * 4. Violates design principles
 */
public class FactoryBadDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        FACTORY METHOD PATTERN - BAD DESIGN DEMO         ");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n📋 Demonstration of Problems with Bad Design:");
        System.out.println("  1. Multiple if-else statements for object creation");
        System.out.println("  2. Business logic mixed with creation logic");
        System.out.println("  3. Violates Open/Closed Principle");
        System.out.println("  4. Code duplication");
        System.out.println("  5. Hard to maintain and extend");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Create bad service
        NotificationServiceBad service = new NotificationServiceBad();

        System.out.println("\n🔴 DEMONSTRATING BAD DESIGN:");
        System.out.println("─────────────────────────────────────────────────────────");

        // Send different types of notifications
        System.out.println("\n1️⃣ SENDING EMAIL NOTIFICATION:");
        service.sendNotification("EMAIL", "Assignment uploaded to LMS");

        System.out.println("\n2️⃣ SENDING SMS NOTIFICATION:");
        service.sendNotification("SMS", "Exam starts tomorrow at 9 AM");

        System.out.println("\n3️⃣ SENDING PUSH NOTIFICATION:");
        service.sendNotification("PUSH", "New notice published");

        // Demonstrate code duplication with bulk send
        System.out.println("\n4️⃣ DEMONSTRATING CODE DUPLICATION:");
        String[] messages = {
                "Message 1: Assignment uploaded",
                "Message 2: Exam schedule updated",
                "Message 3: Holiday announcement"
        };
        service.sendBulkNotification("EMAIL", messages);

        System.out.println("\n5️⃣ DEMONSTRATING EXTENSIBILITY PROBLEM:");
        System.out.println("❌ To add a new notification type (e.g., WhatsApp):");
        System.out.println("   - Must modify the sendNotification() method");
        System.out.println("   - Must modify the sendBulkNotification() method");
        System.out.println("   - Violates Open/Closed Principle");
        System.out.println("   - Risk of introducing bugs in existing code");

        System.out.println("\n6️⃣ DEMONSTRATING INVALID TYPE:");
        try {
            service.sendNotification("WHATSAPP", "Test message");
        } catch (IllegalArgumentException e) {
            System.err.println("❌ Exception caught: " + e.getMessage());
            System.out.println("   Note: Adding new type requires modifying code!");
        }

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("PROBLEMS SUMMARY:");
        System.out.println("  ❌ Multiple if-else statements");
        System.out.println("  ❌ Code duplication (bulk vs single send)");
        System.out.println("  ❌ Violates Open/Closed Principle");
        System.out.println("  ❌ Tight coupling");
        System.out.println("  ❌ Low maintainability");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}