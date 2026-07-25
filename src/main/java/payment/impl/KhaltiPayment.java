package payment.impl;

import payment.PaymentStrategy;

public class KhaltiPayment implements PaymentStrategy {
    private static final String PAYMENT_METHOD = "KHALTI";
    private String khaltiToken;
    private String transactionId;

    public KhaltiPayment() {
        this.khaltiToken = generateKhaltiToken();
        this.transactionId = "KH-" + System.currentTimeMillis();
        System.out.println("🔑 Khalti token generated: " + khaltiToken);
    }

    @Override
    public void pay(double amount, String studentId) {
        System.out.println("\n📱 Processing Khalti payment...");
        System.out.println("   Amount: Rs. " + amount);
        System.out.println("   Student ID: " + studentId);
        System.out.println("   Token: " + khaltiToken);
        System.out.println("   Transaction ID: " + transactionId);

        validatePayment();

        boolean isSuccessful = processKhaltiTransaction(amount);
        if (isSuccessful) {
            System.out.println("✅ Khalti payment successful!");
            generateReceipt(studentId, amount);
        } else {
            System.out.println("❌ Khalti payment failed!");
            throw new RuntimeException("Khalti payment processing failed");
        }
    }

    @Override
    public String getPaymentMethodName() {
        return PAYMENT_METHOD;
    }

    @Override
    public void validatePayment() {
        System.out.println("   Validating Khalti payment...");
        if (khaltiToken == null || khaltiToken.isEmpty()) {
            throw new IllegalStateException("Khalti token is invalid");
        }
        System.out.println("   ✅ Khalti validation successful");
    }

    @Override
    public String generateReceipt(String studentId, double amount) {
        return String.format(
                "📋 KHALTI RECEIPT\n" +
                        "   Student: %s\n" +
                        "   Amount: Rs. %.2f\n" +
                        "   Transaction ID: %s\n" +
                        "   Date: %s\n" +
                        "   Status: SUCCESSFUL",
                studentId, amount, transactionId, new java.util.Date()
        );
    }

    private String generateKhaltiToken() {
        return "KHALTI_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
    }

    private boolean processKhaltiTransaction(double amount) {
        System.out.println("   Processing Khalti transaction...");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}