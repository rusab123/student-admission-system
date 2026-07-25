package payment.impl;

import payment.PaymentStrategy;

public class EsewaPayment implements PaymentStrategy {
    private static final String PAYMENT_METHOD = "ESEWA";
    private String merchantId;
    private String secretKey;
    private String transactionId;

    public EsewaPayment() {
        this.merchantId = "MERCHANT_" + System.currentTimeMillis();
        this.secretKey = "SECRET_" + System.currentTimeMillis();
        this.transactionId = "ES-" + System.currentTimeMillis();
        System.out.println("🔐 eSewa merchant initialized: " + merchantId);
    }

    @Override
    public void pay(double amount, String studentId) {
        System.out.println("\n📱 Processing eSewa payment...");
        System.out.println("   Amount: Rs. " + amount);
        System.out.println("   Student ID: " + studentId);
        System.out.println("   Merchant ID: " + merchantId);
        System.out.println("   Transaction ID: " + transactionId);

        validatePayment();

        boolean isSuccessful = processEsewaTransaction(amount);
        if (isSuccessful) {
            System.out.println("✅ eSewa payment successful!");
            generateReceipt(studentId, amount);
        } else {
            System.out.println("❌ eSewa payment failed!");
            throw new RuntimeException("eSewa payment processing failed");
        }
    }

    @Override
    public String getPaymentMethodName() {
        return PAYMENT_METHOD;
    }

    @Override
    public void validatePayment() {
        System.out.println("   Validating eSewa payment...");
        if (merchantId == null || secretKey == null) {
            throw new IllegalStateException("eSewa credentials are invalid");
        }
        System.out.println("   ✅ eSewa validation successful");
    }

    @Override
    public String generateReceipt(String studentId, double amount) {
        return String.format(
                "📋 ESEWA RECEIPT\n" +
                        "   Student: %s\n" +
                        "   Amount: Rs. %.2f\n" +
                        "   Transaction ID: %s\n" +
                        "   Date: %s\n" +
                        "   Status: SUCCESSFUL",
                studentId, amount, transactionId, new java.util.Date()
        );
    }

    private boolean processEsewaTransaction(double amount) {
        System.out.println("   Processing eSewa transaction...");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}