package payment;

import payment.impl.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class StrategyPatternTest {

    private PaymentService paymentService;
    private PaymentContext paymentContext;

    @BeforeEach
    void setUp() {
        paymentService = PaymentService.getInstance();
        paymentContext = new PaymentContext("STU001", 50000.0);
    }

    @Test
    @DisplayName("Verify Khalti payment executed")
    void testKhaltiPaymentExecuted() {
        PaymentStrategy strategy = paymentService.getPaymentStrategy("KHALTI");
        paymentContext.setPaymentStrategy(strategy);
        assertNotNull(strategy);
        assertDoesNotThrow(() -> paymentContext.processPayment());
        assertTrue(strategy instanceof KhaltiPayment);
        assertEquals("KHALTI", strategy.getPaymentMethodName());
    }

    @Test
    @DisplayName("Verify eSewa payment executed")
    void testEsewaPaymentExecuted() {
        PaymentStrategy strategy = paymentService.getPaymentStrategy("ESEWA");
        paymentContext.setPaymentStrategy(strategy);
        assertNotNull(strategy);
        assertDoesNotThrow(() -> paymentContext.processPayment());
        assertTrue(strategy instanceof EsewaPayment);
        assertEquals("ESEWA", strategy.getPaymentMethodName());
    }

    @Test
    @DisplayName("Verify Bank Transfer executed")
    void testBankTransferExecuted() {
        PaymentStrategy strategy = paymentService.getPaymentStrategy("BANK_TRANSFER");
        paymentContext.setPaymentStrategy(strategy);
        assertNotNull(strategy);
        assertDoesNotThrow(() -> paymentContext.processPayment());
        assertTrue(strategy instanceof BankTransferPayment);
        assertEquals("BANK_TRANSFER", strategy.getPaymentMethodName());
    }

    @Test
    @DisplayName("Verify payment strategy is not null")
    void testPaymentStrategyNotNull() {
        assertNotNull(paymentService.getPaymentStrategy("KHALTI"));
        assertNotNull(paymentService.getPaymentStrategy("ESEWA"));
        assertNotNull(paymentService.getPaymentStrategy("BANK_TRANSFER"));
    }

    @Test
    @DisplayName("Verify strategy can change at runtime")
    void testStrategyCanChangeAtRuntime() {
        PaymentStrategy khalti = paymentService.getPaymentStrategy("KHALTI");
        paymentContext.setPaymentStrategy(khalti);
        assertDoesNotThrow(() -> paymentContext.processPayment());

        PaymentStrategy esewa = paymentService.getPaymentStrategy("ESEWA");
        paymentContext.setPaymentStrategy(esewa);
        assertDoesNotThrow(() -> paymentContext.processPayment());

        PaymentStrategy bank = paymentService.getPaymentStrategy("BANK_TRANSFER");
        paymentContext.setPaymentStrategy(bank);
        assertDoesNotThrow(() -> paymentContext.processPayment());
    }

    @Test
    @DisplayName("Verify unsupported payment method throws exception")
    void testUnsupportedPaymentMethod() {
        assertThrows(IllegalArgumentException.class, () -> {
            paymentService.getPaymentStrategy("INVALID");
        });
    }

    @Test
    @DisplayName("Verify PaymentService is singleton")
    void testPaymentServiceSingleton() {
        PaymentService service1 = PaymentService.getInstance();
        PaymentService service2 = PaymentService.getInstance();
        assertSame(service1, service2);
    }
}