package adapter;

/**
 * Bad Design - Directly using legacy service with incompatible interface
 * Problems:
 * 1. Tight coupling to legacy service
 * 2. Inconsistent method naming
 * 3. Cannot switch to different email services
 * 4. Violates Dependency Inversion Principle
 */
public class NotificationServiceOld {

    private LegacyEmailService legacyEmailService;

    public NotificationServiceOld() {
        this.legacyEmailService = new LegacyEmailService();
    }

    /**
     * Bad Design: Directly calling legacy method
     * Problem: Incompatible interface (sendMail vs sendNotification)
     */
    public void sendNotification(String message) {
        System.out.println("\n🔴 BAD DESIGN - Using Legacy Service Directly");
        System.out.println("Problem: Incompatible interface!");
        System.out.println("Expected: sendNotification(String)");
        System.out.println("Actual:   sendMail(String)");
        System.out.println("─────────────────────────────────────────");

        // Direct call to legacy method - incompatible naming
        legacyEmailService.sendMail(message);

        System.out.println("⚠️  Issue: Interface mismatch!");
        System.out.println("   - New system expects sendNotification()");
        System.out.println("   - Legacy system provides sendMail()");
        System.out.println("   - Cannot easily switch to other services");
    }
}