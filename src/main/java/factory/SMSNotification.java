package factory;

/**
 * SMSNotification Class
 * Concrete implementation for SMS notifications
 */
public class SMSNotification implements Notification {

    private static final String SMS_GATEWAY = "Twilio";
    private static final int MAX_SMS_LENGTH = 160;
    private String senderId = "COLLEGE";
    private String phoneNumber = "9800000000";

    @Override
    public void send(String message) {
        // Validate message
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("SMS message cannot be empty");
        }

        // Check SMS length limit
        String finalMessage = message;
        if (message.length() > MAX_SMS_LENGTH) {
            System.out.println("⚠️ Warning: SMS exceeds " + MAX_SMS_LENGTH + " characters limit");
            System.out.println("📝 Message will be truncated");
            finalMessage = message.substring(0, MAX_SMS_LENGTH);
        }

        System.out.println("📱 SENDING SMS NOTIFICATION");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("To: " + phoneNumber);
        System.out.println("Gateway: " + SMS_GATEWAY);
        System.out.println("Sender ID: " + senderId);
        System.out.println("Message: " + finalMessage);
        System.out.println("Characters: " + finalMessage.length() + "/" + MAX_SMS_LENGTH);
        System.out.println("Status: ✅ Sent successfully");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Simulate SMS sending
        simulateSMSDelivery();
    }

    /**
     * Simulates SMS delivery process
     */
    private void simulateSMSDelivery() {
        try {
            Thread.sleep(80);
            System.out.println("📨 SMS sent via " + SMS_GATEWAY + " gateway");
            System.out.println("📬 SMS delivered to mobile device");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("❌ SMS delivery interrupted");
        }
    }

    /**
     * Set sender ID
     */
    public void setSenderId(String senderId) {
        if (senderId != null && !senderId.isEmpty()) {
            this.senderId = senderId;
            System.out.println("📱 SMS sender ID set to: " + senderId);
        }
    }

    /**
     * Set phone number
     */
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber != null && !phoneNumber.isEmpty()) {
            this.phoneNumber = phoneNumber;
        }
    }

    /**
     * Get the current phone number
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }
}