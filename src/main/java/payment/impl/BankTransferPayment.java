package payment.impl;

import payment.PaymentStrategy;

public class BankTransferPayment implements PaymentStrategy {
    private static final String PAYMENT_METHOD = "BANK_TRANSFER";
    private String accountNumber;
    private String ifscCode;
    private String transactionId;

    public BankTransferPayment() {
        this.accountNumber = generateAccountNumber();
        this.ifscCode = "IFSC" + (System.currentTimeMillis() % 10000);
        this.transactionId = "BT-" + System.currentTimeMillis();
        System.out.println("🏦 Bank account initialized: " + accountNumber);
    }

    @Override
    public void pay(double amount, String studentId) {
        System.out.println("\n🏦 Processing Bank Transfer...");
        System.out.println("   Amount: Rs. " + amount);
        System.out.println("   Student ID: " + studentId);
        System.out.println("   Account Number: " + accountNumber);
        System.out.println("   IFSC Code: " + ifscCode);
        System.out.println("   Transaction ID: " + transactionId);

        validatePayment();

        boolean isSuccessful = processBankTransfer(amount);
        if (isSuccessful) {
            System.out.println("✅ Bank Transfer successful!");
            generateReceipt(studentId, amount);
        } else {
            System.out.println("❌ Bank Transfer failed!");
            throw new RuntimeException("Bank Transfer processing failed");
        }
    }

    @Override
    public String getPaymentMethodName() {
        return PAYMENT_METHOD;
    }

    @Override
    public void validatePayment() {
        System.out.println("   Validating Bank Transfer...");
        if (accountNumber == null || ifscCode == null) {
            throw new IllegalStateException("Bank account details are invalid");
        }
        System.out.println("   ✅ Bank Transfer validation successful");
    }

    @Override
    public String generateReceipt(String studentId, double amount) {
        return String.format(
                "📋 BANK TRANSFER RECEIPT\n" +
                        "   Student: %s\n" +
                        "   Amount: Rs. %.2f\n" +
                        "   Transaction ID: %s\n" +
                        "   Account: %s\n" +
                        "   IFSC: %s\n" +
                        "   Date: %s\n" +
                        "   Status: SUCCESSFUL",
                studentId, amount, transactionId, accountNumber, ifscCode, new java.util.Date()
        );
    }

    private String generateAccountNumber() {
        return "ACC" + (System.currentTimeMillis() % 100000000);
    }

    private boolean processBankTransfer(double amount) {
        System.out.println("   Processing Bank Transfer...");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return true;
    }
}