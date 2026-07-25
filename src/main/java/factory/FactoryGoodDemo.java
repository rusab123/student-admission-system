package factory;

import java.util.HashMap;
import java.util.Map;

/**
 * FactoryGoodDemo Class
 * Demonstrates the benefits of using Factory Method Pattern.
 *
 * Benefits demonstrated:
 * 1. Clean code
 * 2. Easy to extend
 * 3. Single Responsibility
 * 4. Loose coupling
 * 5. High maintainability
 */
public class FactoryGoodDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("        FACTORY METHOD PATTERN - GOOD DESIGN DEMO         ");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n📋 Benefits of Good Design:");
        System.out.println("  ✅ Centralized object creation");
        System.out.println("  ✅ Open/Closed Principle compliance");
        System.out.println("  ✅ Single Responsibility Principle");
        System.out.println("  ✅ Loose coupling");
        System.out.println("  ✅ Easy to maintain and extend");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Create good service
        NotificationServiceGood service = new NotificationServiceGood();

        System.out.println("\n🟢 DEMONSTRATING GOOD DESIGN:");
        System.out.println("─────────────────────────────────────────────────────────");

        // 1. Send different types of notifications
        System.out.println("\n1️⃣ SENDING EMAIL NOTIFICATION:");
        service.sendNotification("EMAIL", "Assignment uploaded to LMS");

        System.out.println("\n2️⃣ SENDING SMS NOTIFICATION:");
        service.sendNotification("SMS", "Exam starts tomorrow at 9 AM");

        System.out.println("\n3️⃣ SENDING PUSH NOTIFICATION:");
        service.sendNotification("PUSH", "New notice published");

        // 2. Send notification with configuration
        System.out.println("\n4️⃣ SENDING CONFIGURED NOTIFICATIONS:");

        Map<String, Object> emailConfig = new HashMap<>();
        emailConfig.put("priority", true);
        service.sendNotificationWithConfig("EMAIL", "High priority message", emailConfig);

        Map<String, Object> smsConfig = new HashMap<>();
        smsConfig.put("senderId", "COLLEGE");
        service.sendNotificationWithConfig("SMS", "Your OTP is 123456", smsConfig);

        Map<String, Object> pushConfig = new HashMap<>();
        pushConfig.put("deviceToken", "abc123def456");
        service.sendNotificationWithConfig("PUSH", "You have a new message", pushConfig);

        // 3. Send bulk notifications
        System.out.println("\n5️⃣ SENDING BULK NOTIFICATIONS:");
        String[] messages = {
                "Message 1: Assignment uploaded",
                "Message 2: Exam schedule updated",
                "Message 3: Holiday announcement"
        };
        service.sendBulkNotification("EMAIL", messages);

        // 4. Show supported types
        System.out.println("\n6️⃣ SUPPORTED NOTIFICATION TYPES:");
        String[] supportedTypes = service.getSupportedTypes();
        for (String type : supportedTypes) {
            System.out.println("   ✅ " + type);
        }

        // 5. Demonstrate extensibility
        System.out.println("\n7️⃣ DEMONSTRATING EXTENSIBILITY:");
        System.out.println("✅ To add a new notification type (e.g., WhatsApp):");
        System.out.println("   1. Create WhatsAppNotification class implementing Notification");
        System.out.println("   2. Register in NotificationFactory");
        System.out.println("   3. No changes to existing code!");
        System.out.println("   ✓ Open/Closed Principle is maintained");

        // 6. Show factory benefits
        System.out.println("\n8️⃣ FACTORY BENEFITS:");
        System.out.println("   ✅ Centralized creation logic");
        System.out.println("   ✅ Consistent object creation");
        System.out.println("   ✅ Easy to add new types");
        System.out.println("   ✅ Improved testability");
        System.out.println("   ✅ Clean separation of concerns");

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("BENEFITS SUMMARY:");
        System.out.println("  ✅ Clean, maintainable code");
        System.out.println("  ✅ Easy to extend with new notification types");
        System.out.println("  ✅ Follows design principles");
        System.out.println("  ✅ High quality software attributes");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}