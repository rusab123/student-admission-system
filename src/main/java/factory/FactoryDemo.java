package factory;

import java.util.HashMap;
import java.util.Map;

/**
 * FactoryDemo - Demonstrates all notification types
 */
public class FactoryDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("          FACTORY PATTERN - NOTIFICATION SYSTEM           ");
        System.out.println("═══════════════════════════════════════════════════════════");

        NotificationServiceGood service = new NotificationServiceGood();

        System.out.println("\n📋 Supported Notification Types:");
        for (String type : service.getSupportedTypes()) {
            System.out.println("   ✅ " + type);
        }

        // ============ 1. Simple Notifications ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("1️⃣ SIMPLE NOTIFICATIONS");
        System.out.println("=".repeat(60));

        // Email
        service.sendNotification("EMAIL", "Welcome to the college!");

        // SMS
        service.sendNotification("SMS", "Your admission is confirmed.");

        // Push
        service.sendNotification("PUSH", "New notice published.");

        // ============ 2. Configured Notifications ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("2️⃣ CONFIGURED NOTIFICATIONS");
        System.out.println("=".repeat(60));

        // Configured Email
        Map<String, Object> emailConfig = new HashMap<>();
        emailConfig.put("recipient", "student@example.com");
        emailConfig.put("priority", true);
        service.sendNotificationWithConfig("EMAIL", "High priority message", emailConfig);

        // Configured SMS
        Map<String, Object> smsConfig = new HashMap<>();
        smsConfig.put("senderId", "COLLEGE");
        smsConfig.put("phoneNumber", "9800000000");
        service.sendNotificationWithConfig("SMS", "Your OTP is 123456", smsConfig);

        // Configured Push
        Map<String, Object> pushConfig = new HashMap<>();
        pushConfig.put("deviceToken", "ABC123DEF456");
        pushConfig.put("appName", "PCPS College App");
        service.sendNotificationWithConfig("PUSH", "You have a new message", pushConfig);

        // ============ 3. Bulk Notifications ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("3️⃣ BULK NOTIFICATIONS");
        System.out.println("=".repeat(60));

        String[] messages = {
                "Message 1: Assignment uploaded",
                "Message 2: Exam schedule updated",
                "Message 3: Holiday announcement"
        };
        service.sendBulkNotification("EMAIL", messages);

        // ============ 4. Test Invalid Type ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("4️⃣ INVALID TYPE HANDLING");
        System.out.println("=".repeat(60));

        try {
            service.sendNotification("WHATSAPP", "Test message");
        } catch (IllegalArgumentException e) {
            System.out.println("✅ Exception caught: " + e.getMessage());
        }

        // ============ Summary ============
        System.out.println("\n" + "=".repeat(60));
        System.out.println("✅ NOTIFICATION SYSTEM DEMO COMPLETED");
        System.out.println("=".repeat(60));
        System.out.println("Pattern Used: Factory Method Pattern");
        System.out.println("Benefits:");
        System.out.println("  ✅ Centralized object creation");
        System.out.println("  ✅ Easy to extend with new types");
        System.out.println("  ✅ Consistent notification interface");
        System.out.println("  ✅ Configuration support");
        System.out.println("=".repeat(60));
    }
}