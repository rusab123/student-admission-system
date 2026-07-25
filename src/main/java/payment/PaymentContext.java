package payment;

public class PaymentContext {
    private PaymentStrategy paymentStrategy;
    private String studentId;
    private double amount;
    private String paymentDescription;

    public PaymentContext(String studentId, double amount) {
        this.studentId = studentId;
        this.amount = amount;
        this.paymentDescription = "Fee Payment";
    }

    public PaymentContext(String studentId, double amount, String description) {
        this.studentId = studentId;
        this.amount = amount;
        this.paymentDescription = description;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
        System.out.println("💳 Payment method set to: " + paymentStrategy.getPaymentMethodName());
    }

    public void processPayment() {
        if (paymentStrategy == null) {
            throw new IllegalStateException("Payment strategy not set!");
        }

        System.out.println("\n═══════════════════════════════════════");
        System.out.println("💰 " + paymentDescription);
        System.out.println("═══════════════════════════════════════");
        System.out.println("Student ID: " + studentId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Method: " + paymentStrategy.getPaymentMethodName());
        System.out.println("─────────────────────────────────────");

        paymentStrategy.pay(amount, studentId);

        System.out.println("─────────────────────────────────────");
        System.out.println("✅ Payment Process Completed!");
        System.out.println("═══════════════════════════════════════\n");
    }
}