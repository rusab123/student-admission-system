package factory;

/**
 * Notification Interface
 * Defines the contract for all notification types
 */
public interface Notification {

    /**
     * Sends a notification with the given message
     * @param message The message to be sent
     */
    void send(String message);

    /**
     * Default method to get notification type
     * @return The type of notification
     */
    default String getType() {
        return this.getClass().getSimpleName().replace("Notification", "");
    }
}