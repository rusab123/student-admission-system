package payment;

public interface PaymentStrategy {
    void pay(double amount, String studentId);
    String getPaymentMethodName();
    void validatePayment();
    String generateReceipt(String studentId, double amount);
}