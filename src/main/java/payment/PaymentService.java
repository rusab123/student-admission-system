package payment;

import payment.impl.*;

public class PaymentService {
    private static PaymentService instance;

    private PaymentService() {
        System.out.println("📦 Payment Service initialized (Singleton)");
    }

    public static PaymentService getInstance() {
        if (instance == null) {
            instance = new PaymentService();
        }
        return instance;
    }

    public PaymentStrategy getPaymentStrategy(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment method cannot be null or empty");
        }

        switch (paymentMethod.toUpperCase()) {
            case "KHALTI":
                return new KhaltiPayment();
            case "ESEWA":
                return new EsewaPayment();
            case "BANK_TRANSFER":
                return new BankTransferPayment();
            default:
                throw new IllegalArgumentException("Unsupported payment method: " + paymentMethod);
        }
    }
}