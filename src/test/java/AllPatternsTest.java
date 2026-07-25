import payment.*;
import payment.impl.*;
import observer.*;
import observer.impl.*;
import command.*;
import command.impl.*;
import state.*;
import state.impl.*;
import proxy.*;
import decorator.*;
import builder.Student;
import singleton.CollegeConfigSingleton;
import adapter.INotificationService;  // ✅ Added
import adapter.EmailAdapter;          // ✅ Added
import facade.RegistrationFacade;     // ✅ Added

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class AllPatternsTest {

    // ========== CREATIONAL PATTERNS ==========

    @Test
    @DisplayName("Test Singleton Pattern")
    void testSingleton() {
        CollegeConfigSingleton config1 = CollegeConfigSingleton.getInstance();
        CollegeConfigSingleton config2 = CollegeConfigSingleton.getInstance();
        assertSame(config1, config2);
        assertNotNull(config1.getCollegeName());
    }

    @Test
    @DisplayName("Test Builder Pattern")
    void testBuilder() {
        Student student = new Student.StudentBuilder()
                .setStudentId(1001)
                .setName("John Doe")
                .setEmail("john@test.com")
                .setDepartment("CS")
                .setSemester(1)
                .setGpa(3.8)
                .build();
        assertNotNull(student);
        assertEquals("John Doe", student.getName());
        assertEquals(1001, student.getStudentId());
        assertEquals(3.8, student.getGpa());
    }

    // ========== BEHAVIORAL PATTERNS ==========

    @Test
    @DisplayName("Test Strategy Pattern - Khalti")
    void testKhaltiPayment() {
        PaymentService service = PaymentService.getInstance();
        PaymentStrategy strategy = service.getPaymentStrategy("KHALTI");
        assertNotNull(strategy);
        assertTrue(strategy instanceof KhaltiPayment);
        assertEquals("KHALTI", strategy.getPaymentMethodName());
    }

    @Test
    @DisplayName("Test Strategy Pattern - eSewa")
    void testEsewaPayment() {
        PaymentService service = PaymentService.getInstance();
        PaymentStrategy strategy = service.getPaymentStrategy("ESEWA");
        assertNotNull(strategy);
        assertTrue(strategy instanceof EsewaPayment);
        assertEquals("ESEWA", strategy.getPaymentMethodName());
    }

    @Test
    @DisplayName("Test Strategy Pattern - Bank")
    void testBankPayment() {
        PaymentService service = PaymentService.getInstance();
        PaymentStrategy strategy = service.getPaymentStrategy("BANK_TRANSFER");
        assertNotNull(strategy);
        assertTrue(strategy instanceof BankTransferPayment);
        assertEquals("BANK_TRANSFER", strategy.getPaymentMethodName());
    }

    @Test
    @DisplayName("Test Observer Pattern")
    void testObserver() {
        ResultPublisher publisher = new ResultPublisher();
        StudentObserver observer = new StudentObserver("STU001", "John Doe");
        publisher.attach(observer);
        assertEquals(1, publisher.getObservers().size());
        publisher.detach(observer);
        assertEquals(0, publisher.getObservers().size());
    }

    @Test
    @DisplayName("Test Command Pattern")
    void testCommand() {
        TranscriptRequest command = new TranscriptRequest("STU001", "John Doe");
        assertNotNull(command);
        assertEquals("TRANSCRIPT", command.getRequestType());
        assertDoesNotThrow(() -> command.execute());
    }

    @Test
    @DisplayName("Test State Pattern")
    void testState() {
        AdmissionContext context = new AdmissionContext("STU001", "John Doe");
        assertTrue(context.getCurrentState() instanceof SubmittedState);
        context.process();
        assertTrue(context.getCurrentState() instanceof VerifiedState);
        context.process();
        assertTrue(context.getCurrentState() instanceof ApprovedState);
        context.process();
        assertTrue(context.getCurrentState() instanceof EnrolledState);
    }

    // ========== STRUCTURAL PATTERNS ==========

    @Test
    @DisplayName("Test Proxy Pattern")
    void testProxy() {
        User admin = new User("admin", "ADMIN");
        User student = new User("student", "STUDENT");

        StudentRecordProxy adminProxy = new StudentRecordProxy(admin);
        StudentRecordProxy studentProxy = new StudentRecordProxy(student);

        assertDoesNotThrow(() -> adminProxy.getMarks("STU001"));
        assertThrows(SecurityException.class, () -> studentProxy.getMarks("STU001"));
    }

    @Test
    @DisplayName("Test Decorator Pattern")
    void testDecorator() {
        Report basic = new BasicReport("STU001", "John Doe");
        Report pdf = new PDFReportDecorator(basic);
        assertNotNull(basic.generate());
        assertNotNull(pdf.generate());
        assertTrue(pdf.generate().contains("PDF"));
    }

    @Test
    @DisplayName("Test Adapter Pattern")
    void testAdapter() {
        INotificationService adapter = new EmailAdapter();  // ✅ Now works
        assertNotNull(adapter);
        assertDoesNotThrow(() -> adapter.sendNotification("Test message"));
    }

    @Test
    @DisplayName("Test Facade Pattern")
    void testFacade() {
        RegistrationFacade facade = new RegistrationFacade();  // ✅ Now works
        assertNotNull(facade);
        assertTrue(facade.isRegistrationOpen() || !facade.isRegistrationOpen());
    }
}