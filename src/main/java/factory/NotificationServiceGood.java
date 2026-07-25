package factory;

import java.util.Map;
import java.util.logging.Logger;

/**
 * NotificationServiceGood Class
 * This is the good design using Factory Method Pattern.
 */
public class NotificationServiceGood {

    private static final Logger LOGGER = Logger.getLogger(NotificationServiceGood.class.getName());

    /**
     * Sends a notification using the Factory Pattern
     * @param type The type of notification
     * @param message The message to send
     */
    public void sendNotification(String type, String message) {
        System.out.println("\n🟢 SENDING NOTIFICATION");
        System.out.println("Type: " + type);
        System.out.println("Message: " + message);
        System.out.println("─────────────────────────────────────");

        try {
            // Create notification using factory
            Notification notification = NotificationFactory.createNotification(type);

            // Send notification
            notification.send(message);

            LOGGER.info("Notification sent successfully: " + type);

        } catch (IllegalArgumentException e) {
            LOGGER.severe("Failed to send notification: " + e.getMessage());
            System.err.println("❌ Error: " + e.getMessage());
            throw e;
        }

        System.out.println("─────────────────────────────────────");
    }

    /**
     * Sends a notification with configuration
     * @param type The type of notification
     * @param message The message to send
     * @param config Configuration for the notification
     */
    public void sendNotificationWithConfig(String type, String message, Map<String, Object> config) {
        System.out.println("\n🟢 SENDING CONFIGURED NOTIFICATION");
        System.out.println("Type: " + type);
        System.out.println("Message: " + message);
        System.out.println("Configuration: " + config);
        System.out.println("─────────────────────────────────────");

        try {
            // Create configured notification using factory
            Notification notification = NotificationFactory.createNotification(type, config);
            notification.send(message);

            LOGGER.info("Configured notification sent successfully: " + type);

        } catch (IllegalArgumentException e) {
            LOGGER.severe("Failed to send configured notification: " + e.getMessage());
            throw e;
        }

        System.out.println("─────────────────────────────────────");
    }

    /**
     * Sends bulk notifications
     * @param type The type of notification
     * @param messages Array of messages
     */
    public void sendBulkNotification(String type, String[] messages) {
        System.out.println("\n📦 SENDING BULK NOTIFICATIONS");
        System.out.println("Type: " + type);
        System.out.println("Number of messages: " + messages.length);
        System.out.println("─────────────────────────────────────");

        try {
            // Create notification once using factory
            Notification notification = NotificationFactory.createNotification(type);

            // Send all messages using the same notification instance
            int count = 0;
            for (String message : messages) {
                notification.send(message);
                count++;
                System.out.println("  ✓ Sent message " + count + "/" + messages.length);
            }

            LOGGER.info("Bulk notifications sent successfully: " + messages.length + " messages");

        } catch (IllegalArgumentException e) {
            LOGGER.severe("Failed to send bulk notifications: " + e.getMessage());
            throw e;
        }

        System.out.println("─────────────────────────────────────");
    }

    /**
     * Gets supported notification types
     * @return Array of supported types
     */
    public String[] getSupportedTypes() {
        return NotificationFactory.getSupportedTypes();
    }

    /**
     * Checks if a notification type is supported
     * @param type The type to check
     * @return true if supported
     */
    public boolean isTypeSupported(String type) {
        return NotificationFactory.isSupported(type);
    }
}