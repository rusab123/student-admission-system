package factory;

/**
 * NotificationServiceBad Class
 * This is the bad design with multiple if-else statements.
 *
 * Problems:
 * 1. Violates Open/Closed Principle
 * 2. High cyclomatic complexity
 * 3. Tight coupling between logic and creation
 * 4. Hard to test
 * 5. Code duplication if used elsewhere
 */
public class NotificationServiceBad {

    /**
     * Sends a notification based on the type
     * This method contains multiple if-else statements which is a bad design.
     *
     * Problems identified:
     * 1. Adding new notification types requires modifying this method
     * 2. Business logic and creation logic are mixed
     * 3. Hard to unit test
     * 4. Violates Single Responsibility Principle
     * 5. Code is not extensible
     */
    public void sendNotification(String type, String message) {
        System.out.println("\n🔴 SENDING NOTIFICATION (Bad Design)");
        System.out.println("Type: " + type);
        System.out.println("Message: " + message);
        System.out.println("─────────────────────────────────────");

        // Multiple if-else statements - BAD DESIGN
        if (type.equalsIgnoreCase("EMAIL")) {
            System.out.println("📧 Sending email: " + message);
            System.out.println("Email sent successfully!");
            System.out.println("Email provider: SMTP");
            System.out.println("Status: Delivered");

        } else if (type.equalsIgnoreCase("SMS")) {
            System.out.println("📱 Sending SMS: " + message);
            System.out.println("SMS sent successfully!");
            System.out.println("SMS gateway: Twilio");
            System.out.println("Status: Sent");

        } else if (type.equalsIgnoreCase("PUSH")) {
            System.out.println("🔔 Sending push notification: " + message);
            System.out.println("Push notification sent successfully!");
            System.out.println("Platform: Firebase");
            System.out.println("Status: Delivered");

        } else {
            System.err.println("❌ ERROR: Invalid notification type: " + type);
            throw new IllegalArgumentException("Invalid notification type: " + type);
        }

        System.out.println("─────────────────────────────────────");
    }

    /**
     * Additional method that also uses if-else - shows duplication problem
     */
    public void sendBulkNotification(String type, String[] messages) {
        System.out.println("\n📦 Sending bulk notifications");
        System.out.println("Type: " + type);
        System.out.println("Number of messages: " + messages.length);

        // Duplicated if-else logic - BAD DESIGN
        for (String message : messages) {
            if (type.equalsIgnoreCase("EMAIL")) {
                System.out.println("📧 Bulk email: " + message);
            } else if (type.equalsIgnoreCase("SMS")) {
                System.out.println("📱 Bulk SMS: " + message);
            } else if (type.equalsIgnoreCase("PUSH")) {
                System.out.println("🔔 Bulk push: " + message);
            } else {
                throw new IllegalArgumentException("Invalid notification type: " + type);
            }
        }
    }
}