package factory;

/**
 * PushNotification Class
 * Concrete implementation for push notifications
 */
public class PushNotification implements Notification {

    private static final String PLATFORM = "Firebase Cloud Messaging (FCM)";
    private static final String[] SUPPORTED_DEVICES = {"Android", "iOS", "Web"};
    private String deviceToken = "NOT_REGISTERED";
    private String appName = "College App";

    @Override
    public void send(String message) {
        // Validate message
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Push notification message cannot be empty");
        }

        System.out.println("🔔 SENDING PUSH NOTIFICATION");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("App: " + appName);
        System.out.println("Platform: " + PLATFORM);
        System.out.println("Device Token: " + deviceToken);
        System.out.println("Supported Devices: " + String.join(", ", SUPPORTED_DEVICES));
        System.out.println("Message: " + message);
        System.out.println("Status: ✅ Delivered successfully");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Simulate push notification sending
        simulatePushDelivery();
    }

    /**
     * Simulates push notification delivery process
     */
    private void simulatePushDelivery() {
        try {
            Thread.sleep(120);
            System.out.println("📨 Push notification sent via " + PLATFORM);
            System.out.println("📬 Push notification delivered to device");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("❌ Push notification delivery interrupted");
        }
    }

    /**
     * Set device token for push notification
     */
    public void setDeviceToken(String deviceToken) {
        this.deviceToken = deviceToken;
        if (deviceToken != null && !deviceToken.isEmpty() && !deviceToken.equals("NOT_REGISTERED")) {
            System.out.println("📱 Device token registered: " + deviceToken);
        }
    }

    /**
     * Set app name
     */
    public void setAppName(String appName) {
        if (appName != null && !appName.isEmpty()) {
            this.appName = appName;
        }
    }

    /**
     * Get supported device platforms
     */
    public String[] getSupportedDevices() {
        return SUPPORTED_DEVICES.clone();
    }

    /**
     * Get the current device token
     */
    public String getDeviceToken() {
        return deviceToken;
    }
}