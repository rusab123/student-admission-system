package factory;

/**
 * EmailNotification Class
 * Concrete implementation for email notifications
 */
public class EmailNotification implements Notification {

    private static final String EMAIL_PROVIDER = "SMTP";
    private boolean highPriority = false;
    private String recipient = "student@college.edu";

    @Override
    public void send(String message) {
        // Validate message
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Email message cannot be empty");
        }

        System.out.println("📧 SENDING EMAIL NOTIFICATION");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("To: " + recipient);
        System.out.println("Provider: " + EMAIL_PROVIDER);
        System.out.println("Priority: " + (highPriority ? "🔴 HIGH" : "🟢 NORMAL"));
        System.out.println("Message: " + message);
        System.out.println("Status: ✅ Delivered successfully");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Simulate email delivery
        simulateEmailDelivery();
    }

    /**
     * Simulates email delivery process
     */
    private void simulateEmailDelivery() {
        try {
            Thread.sleep(100);
            System.out.println("📨 Email sent to SMTP server");
            System.out.println("📬 Email delivered to recipient");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("❌ Email delivery interrupted");
        }
    }

    /**
     * Set recipient email address
     */
    public void setRecipient(String recipient) {
        if (recipient != null && !recipient.isEmpty()) {
            this.recipient = recipient;
        }
    }

    /**
     * Set priority flag
     */
    public void setPriority(boolean highPriority) {
        this.highPriority = highPriority;
        if (highPriority) {
            System.out.println("🔴 Email marked as high priority");
        }
    }

    /**
     * Get the current recipient
     */
    public String getRecipient() {
        return recipient;
    }
}