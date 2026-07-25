package adapter;

/**
 * AdapterDemo - Demonstrates the Adapter Pattern
 */
public class AdapterDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("         ADAPTER PATTERN - LEGACY EMAIL INTEGRATION       ");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n📋 Problem:");
        System.out.println("   New system expects sendNotification(String)");
        System.out.println("   Legacy system provides sendMail(String)");
        System.out.println("   Incompatible interfaces!");
        System.out.println("═══════════════════════════════════════════════════════════");

        // ============ BAD DESIGN DEMO ============
        System.out.println("\n🔴 DEMONSTRATING BAD DESIGN:");
        NotificationServiceOld badService = new NotificationServiceOld();
        badService.sendNotification("Welcome to PCPS College!");

        // ============ GOOD DESIGN DEMO ============
        System.out.println("\n🟢 DEMONSTRATING GOOD DESIGN (Adapter Pattern):");

        // Create adapter
        INotificationService adapter = new EmailAdapter();

        // Create notification service with adapter
        NotificationService goodService = new NotificationService(adapter);

        // Send notification through adapter
        goodService.send("Welcome to PCPS College - Your admission is confirmed!");

        // ============ BENEFITS SUMMARY ============
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("✅ BENEFITS OF ADAPTER PATTERN");
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("  1. Makes incompatible interfaces work together");
        System.out.println("  2. Allows using legacy code without modification");
        System.out.println("  3. Provides a unified interface for the client");
        System.out.println("  4. Easy to add new email providers");
        System.out.println("  5. Improves testability (can mock adapter)");
        System.out.println("  6. Follows Open/Closed Principle");
        System.out.println("  7. Decouples client code from legacy system");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}