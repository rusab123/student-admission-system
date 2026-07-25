package service;

import payment.PaymentContext;
import payment.PaymentService;
import payment.PaymentStrategy;

/**
 * StudentFeePaymentService - Handles student fee payments
 * Uses Strategy Pattern for different payment methods
 */
public class StudentFeePaymentService {

    private PaymentService paymentService;

    public StudentFeePaymentService() {
        this.paymentService = PaymentService.getInstance();
    }

    /**
     * Process fee payment for a student
     * @param studentId - Student ID
     * @param amount - Amount to pay
     * @param paymentMethod - KHALTI, ESEWA, or BANK_TRANSFER
     */
    public void payFee(String studentId, double amount, String paymentMethod) {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("           💰 FEE PAYMENT PROCESS                        ");
        System.out.println("═══════════════════════════════════════════════════════════");

        // Step 1: Get the payment strategy
        System.out.println("\n📌 Step 1: Selecting payment method...");
        PaymentStrategy strategy = paymentService.getPaymentStrategy(paymentMethod);
        System.out.println("✅ Payment method selected: " + strategy.getPaymentMethodName());

        // Step 2: Create payment context
        System.out.println("\n📌 Step 2: Initializing payment...");
        PaymentContext context = new PaymentContext(studentId, amount, "Student Fee Payment");
        context.setPaymentStrategy(strategy);

        // Step 3: Process payment
        System.out.println("\n📌 Step 3: Processing payment...");
        context.processPayment();

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("✅ FEE PAYMENT COMPLETED SUCCESSFULLY!");
        System.out.println("   Student ID: " + studentId);
        System.out.println("   Amount: Rs. " + amount);
        System.out.println("   Method: " + paymentMethod);
        System.out.println("═══════════════════════════════════════════════════════════");
    }

    /**
     * Process fee payment with description
     */
    public void payFee(String studentId, double amount, String paymentMethod, String description) {
        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("           💰 " + description);
        System.out.println("═══════════════════════════════════════════════════════════");

        PaymentStrategy strategy = paymentService.getPaymentStrategy(paymentMethod);
        PaymentContext context = new PaymentContext(studentId, amount, description);
        context.setPaymentStrategy(strategy);
        context.processPayment();

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("✅ PAYMENT COMPLETED!");
        System.out.println("   Student ID: " + studentId);
        System.out.println("   Amount: Rs. " + amount);
        System.out.println("   Method: " + paymentMethod);
        System.out.println("═══════════════════════════════════════════════════════════");
    }

    /**
     * Pay tuition fee (convenience method)
     */
    public void payTuitionFee(String studentId, double amount, String paymentMethod) {
        payFee(studentId, amount, paymentMethod, "Tuition Fee Payment");
    }

    /**
     * Pay library fee (convenience method)
     */
    public void payLibraryFee(String studentId, double amount, String paymentMethod) {
        payFee(studentId, amount, paymentMethod, "Library Fee Payment");
    }

    /**
     * Pay hostel fee (convenience method)
     */
    public void payHostelFee(String studentId, double amount, String paymentMethod) {
        payFee(studentId, amount, paymentMethod, "Hostel Fee Payment");
    }

    /**
     * Check if payment method is supported
     */
    public boolean isPaymentMethodSupported(String paymentMethod) {
        try {
            paymentService.getPaymentStrategy(paymentMethod);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Get available payment methods
     */
    public String[] getAvailablePaymentMethods() {
        return new String[]{"KHALTI", "ESEWA", "BANK_TRANSFER"};
    }
}