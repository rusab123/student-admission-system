package adapter;

/**
 * Notification Service that uses the adapter
 * Handles all notification-related operations
 */
public class NotificationService {

    private INotificationService notificationService;

    public NotificationService(INotificationService notificationService) {
        this.notificationService = notificationService;
    }

    /**
     * Send a generic notification
     */
    public void send(String message) {
        notificationService.sendNotification(message);
    }

    /**
     * Send a welcome message to a new student
     */
    public void sendWelcomeMessage(String studentName, String studentId, String collegeName) {
        String message = buildWelcomeMessage(studentName, studentId, collegeName);
        send(message);
    }

    /**
     * Send a registration confirmation message
     */
    public void sendRegistrationConfirmation(String studentName, String studentId, String department) {
        String message = buildRegistrationConfirmation(studentName, studentId, department);
        send(message);
    }

    /**
     * Send a payment confirmation message
     */
    public void sendPaymentConfirmation(String studentName, double amount, String paymentMethod) {
        String message = buildPaymentConfirmation(studentName, amount, paymentMethod);
        send(message);
    }

    /**
     * Send a result notification message
     */
    public void sendResultNotification(String studentName, String subject, String result) {
        String message = buildResultNotification(studentName, subject, result);
        send(message);
    }

    /**
     * Send a fee reminder message
     */
    public void sendFeeReminder(String studentName, double amount, String dueDate) {
        String message = buildFeeReminder(studentName, amount, dueDate);
        send(message);
    }

    /**
     * Send a custom message with subject
     */
    public void sendCustomMessage(String recipient, String subject, String body) {
        String message = "Subject: " + subject + "\n\n" + body + "\n\nRecipient: " + recipient;
        send(message);
    }

    // ============================================
    // MESSAGE BUILDERS (Private Helper Methods)
    // ============================================

    private String buildWelcomeMessage(String name, String id, String college) {
        return "Dear " + name + ",\n\n" +
                "Welcome to " + college + "!\n" +
                "Your registration has been successfully completed.\n\n" +
                "📋 Your Details:\n" +
                "  • Student ID: " + id + "\n" +
                "  • College: " + college + "\n\n" +
                "For any queries, please contact the registration office.\n" +
                "We wish you all the best for your academic journey!\n\n" +
                "Regards,\n" +
                college + " Registration Team";
    }

    private String buildRegistrationConfirmation(String name, String id, String department) {
        return "Dear " + name + ",\n\n" +
                "Your registration has been confirmed!\n\n" +
                "📋 Registration Details:\n" +
                "  • Student ID: " + id + "\n" +
                "  • Department: " + department + "\n" +
                "  • Status: Active\n\n" +
                "You can now access the student portal using your student ID.\n\n" +
                "Regards,\n" +
                "Academic College Administration";
    }

    private String buildPaymentConfirmation(String name, double amount, String method) {
        return "Dear " + name + ",\n\n" +
                "Your payment has been confirmed!\n\n" +
                "💰 Payment Details:\n" +
                "  • Amount: Rs. " + amount + "\n" +
                "  • Method: " + method + "\n" +
                "  • Status: Completed\n\n" +
                "Thank you for your payment!\n\n" +
                "Regards,\n" +
                "Academic College Accounts Department";
    }

    private String buildResultNotification(String name, String subject, String result) {
        return "Dear " + name + ",\n\n" +
                "Your results have been published!\n\n" +
                "📊 Result Details:\n" +
                "  • Subject: " + subject + "\n" +
                "  • Result: " + result + "\n\n" +
                "Please check the student portal for more details.\n\n" +
                "Regards,\n" +
                "Academic College Examination Department";
    }

    private String buildFeeReminder(String name, double amount, String dueDate) {
        return "Dear " + name + ",\n\n" +
                "This is a reminder that your fee payment is due.\n\n" +
                "💰 Fee Details:\n" +
                "  • Amount: Rs. " + amount + "\n" +
                "  • Due Date: " + dueDate + "\n\n" +
                "Please make the payment before the due date to avoid late fees.\n\n" +
                "Regards,\n" +
                "Academic College Accounts Department";
    }

    // ============================================
    // GETTER (for testing)
    // ============================================

    public INotificationService getNotificationService() {
        return notificationService;
    }
}