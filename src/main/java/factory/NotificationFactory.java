package factory;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * NotificationFactory Class
 * Factory class that centralizes the creation of notification objects.
 * Implements the Factory Method Pattern.
 */
public class NotificationFactory {

    private static final Logger LOGGER = Logger.getLogger(NotificationFactory.class.getName());
    private static final Map<String, Class<? extends Notification>> NOTIFICATION_TYPES = new HashMap<>();

    // Static block to register notification types
    static {
        NOTIFICATION_TYPES.put("EMAIL", EmailNotification.class);
        NOTIFICATION_TYPES.put("SMS", SMSNotification.class);
        NOTIFICATION_TYPES.put("PUSH", PushNotification.class);
    }

    /**
     * Private constructor to prevent instantiation
     */
    private NotificationFactory() {
        // Factory class should not be instantiated
    }

    /**
     * Creates a notification object based on the type
     * @param type The type of notification to create
     * @return A notification object
     * @throws IllegalArgumentException if type is invalid
     */
    public static Notification createNotification(String type) {
        // Validate input
        if (type == null || type.trim().isEmpty()) {
            LOGGER.severe("Notification type is null or empty");
            throw new IllegalArgumentException("Notification type cannot be null or empty");
        }

        String normalizedType = type.toUpperCase().trim();
        LOGGER.info("Creating notification of type: " + normalizedType);

        // Get the class for the notification type
        Class<? extends Notification> notificationClass = NOTIFICATION_TYPES.get(normalizedType);

        if (notificationClass == null) {
            LOGGER.warning("Invalid notification type: " + normalizedType);
            throw new IllegalArgumentException("Invalid notification type: " + type);
        }

        try {
            // Create and return the notification instance
            Notification notification = notificationClass.getDeclaredConstructor().newInstance();
            LOGGER.info("Notification created successfully: " + notification.getClass().getSimpleName());
            return notification;

        } catch (Exception e) {
            LOGGER.severe("Error creating notification: " + e.getMessage());
            throw new RuntimeException("Failed to create notification: " + e.getMessage(), e);
        }
    }

    /**
     * Creates a notification with additional configuration
     * @param type The type of notification
     * @param config Configuration map
     * @return A configured notification object
     * @throws IllegalArgumentException if type is invalid
     */
    public static Notification createNotification(String type, Map<String, Object> config) {
        // First, create the notification
        Notification notification = createNotification(type);

        // Apply configuration if provided
        if (config != null && !config.isEmpty()) {
            LOGGER.info("Applying configuration to notification");

            if (notification instanceof EmailNotification) {
                EmailNotification email = (EmailNotification) notification;
                if (config.containsKey("recipient")) {
                    email.setRecipient((String) config.get("recipient"));
                }
                if (config.containsKey("priority")) {
                    email.setPriority((Boolean) config.get("priority"));
                }
            } else if (notification instanceof SMSNotification) {
                SMSNotification sms = (SMSNotification) notification;
                if (config.containsKey("senderId")) {
                    sms.setSenderId((String) config.get("senderId"));
                }
                if (config.containsKey("phoneNumber")) {
                    sms.setPhoneNumber((String) config.get("phoneNumber"));
                }
            } else if (notification instanceof PushNotification) {
                PushNotification push = (PushNotification) notification;
                if (config.containsKey("deviceToken")) {
                    push.setDeviceToken((String) config.get("deviceToken"));
                }
                if (config.containsKey("appName")) {
                    push.setAppName((String) config.get("appName"));
                }
            }
        }

        return notification;
    }

    /**
     * Returns all supported notification types
     * @return Array of supported types
     */
    public static String[] getSupportedTypes() {
        return NOTIFICATION_TYPES.keySet().toArray(new String[0]);
    }

    /**
     * Checks if a notification type is supported
     * @param type The type to check
     * @return true if supported, false otherwise
     */
    public static boolean isSupported(String type) {
        if (type == null || type.trim().isEmpty()) {
            return false;
        }
        return NOTIFICATION_TYPES.containsKey(type.toUpperCase().trim());
    }
}