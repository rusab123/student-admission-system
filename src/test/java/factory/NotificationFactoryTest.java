package factory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit Test Cases for Factory Method Pattern
 *
 * Test Cases:
 * 1. Verify Email notification object is created
 * 2. Verify SMS notification object is created
 * 3. Verify Push notification object is created
 * 4. Verify notification object is not null
 * 5. Verify invalid notification type throws exception
 * 6. Verify null notification type throws exception
 * 7. Verify empty notification type throws exception
 * 8. Verify case insensitivity
 * 9. Verify notification send functionality
 * 10. Verify factory returns correct types
 * 11. Verify supported types list
 * 12. Verify type support check
 * 13. Verify configured notification creation
 * 14. Verify bulk notification sending
 * 15. Verify notification interface methods
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class NotificationFactoryTest {

    private Notification emailNotification;
    private Notification smsNotification;
    private Notification pushNotification;
    private NotificationServiceGood service;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        // Create notification objects for testing
        emailNotification = NotificationFactory.createNotification("EMAIL");
        smsNotification = NotificationFactory.createNotification("SMS");
        pushNotification = NotificationFactory.createNotification("PUSH");
        service = new NotificationServiceGood();

        // Capture system output for testing
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    // ============ Test Case 1: Email Notification Creation ============
    @Test
    @Order(1)
    @DisplayName("Test 1: Verify Email notification object is created")
    void testEmailNotificationCreation() {
        System.out.println("\n=== Test 1: Verify Email Notification Creation ===");

        Notification notification = NotificationFactory.createNotification("EMAIL");

        // Assert notification is created successfully
        assertNotNull(notification, "Email notification should not be null");
        assertTrue(notification instanceof EmailNotification,
                "Should be an instance of EmailNotification");
        assertTrue(notification instanceof Notification,
                "Should implement Notification interface");

        // Verify it's not an instance of other types
        assertFalse(notification instanceof SMSNotification,
                "Should not be SMS notification");
        assertFalse(notification instanceof PushNotification,
                "Should not be Push notification");

        // Verify class name
        assertEquals("EmailNotification", notification.getClass().getSimpleName(),
                "Class name should be EmailNotification");

        System.out.println("✓ Email notification creation test passed");
        System.out.println("  Notification type: " + notification.getClass().getSimpleName());
    }

    // ============ Test Case 2: SMS Notification Creation ============
    @Test
    @Order(2)
    @DisplayName("Test 2: Verify SMS notification object is created")
    void testSMSNotificationCreation() {
        System.out.println("\n=== Test 2: Verify SMS Notification Creation ===");

        Notification notification = NotificationFactory.createNotification("SMS");

        // Assert notification is created successfully
        assertNotNull(notification, "SMS notification should not be null");
        assertTrue(notification instanceof SMSNotification,
                "Should be an instance of SMSNotification");
        assertTrue(notification instanceof Notification,
                "Should implement Notification interface");

        // Verify it's not an instance of other types
        assertFalse(notification instanceof EmailNotification,
                "Should not be Email notification");
        assertFalse(notification instanceof PushNotification,
                "Should not be Push notification");

        // Verify class name
        assertEquals("SMSNotification", notification.getClass().getSimpleName(),
                "Class name should be SMSNotification");

        System.out.println("✓ SMS notification creation test passed");
        System.out.println("  Notification type: " + notification.getClass().getSimpleName());
    }

    // ============ Test Case 3: Push Notification Creation ============
    @Test
    @Order(3)
    @DisplayName("Test 3: Verify Push notification object is created")
    void testPushNotificationCreation() {
        System.out.println("\n=== Test 3: Verify Push Notification Creation ===");

        Notification notification = NotificationFactory.createNotification("PUSH");

        // Assert notification is created successfully
        assertNotNull(notification, "Push notification should not be null");
        assertTrue(notification instanceof PushNotification,
                "Should be an instance of PushNotification");
        assertTrue(notification instanceof Notification,
                "Should implement Notification interface");

        // Verify it's not an instance of other types
        assertFalse(notification instanceof EmailNotification,
                "Should not be Email notification");
        assertFalse(notification instanceof SMSNotification,
                "Should not be SMS notification");

        // Verify class name
        assertEquals("PushNotification", notification.getClass().getSimpleName(),
                "Class name should be PushNotification");

        System.out.println("✓ Push notification creation test passed");
        System.out.println("  Notification type: " + notification.getClass().getSimpleName());
    }

    // ============ Test Case 4: Notification Not Null ============
    @Test
    @Order(4)
    @DisplayName("Test 4: Verify notification object is not null")
    void testNotificationNotNull() {
        System.out.println("\n=== Test 4: Verify Notification Not Null ===");

        Notification email = NotificationFactory.createNotification("EMAIL");
        Notification sms = NotificationFactory.createNotification("SMS");
        Notification push = NotificationFactory.createNotification("PUSH");

        // Assert all notifications are not null
        assertNotNull(email, "Email notification should not be null");
        assertNotNull(sms, "SMS notification should not be null");
        assertNotNull(push, "Push notification should not be null");

        // Assert each has a class
        assertNotNull(email.getClass(), "Email should have a class");
        assertNotNull(sms.getClass(), "SMS should have a class");
        assertNotNull(push.getClass(), "Push should have a class");

        // Assert each implements Notification interface
        assertTrue(email instanceof Notification, "Email should implement Notification");
        assertTrue(sms instanceof Notification, "SMS should implement Notification");
        assertTrue(push instanceof Notification, "Push should implement Notification");

        System.out.println("✓ Notification not null test passed");
        System.out.println("  Email class: " + email.getClass().getSimpleName());
        System.out.println("  SMS class: " + sms.getClass().getSimpleName());
        System.out.println("  Push class: " + push.getClass().getSimpleName());
    }

    // ============ Test Case 5: Invalid Notification Type ============
    @Test
    @Order(5)
    @DisplayName("Test 5: Verify invalid notification type throws exception")
    void testInvalidNotificationType() {
        System.out.println("\n=== Test 5: Verify Invalid Notification Type Exception ===");

        // Assert that an IllegalArgumentException is thrown
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            NotificationFactory.createNotification("INVALID");
        });

        // Verify the exception message
        assertNotNull(exception.getMessage(), "Exception should have a message");
        assertTrue(exception.getMessage().contains("Invalid notification type"),
                "Exception message should indicate invalid type");
        assertTrue(exception.getMessage().contains("INVALID"),
                "Exception message should contain the invalid type");

        System.out.println("✓ Invalid notification type test passed");
        System.out.println("  Exception: " + exception.getMessage());
    }

    // ============ Test Case 6: Null Notification Type ============
    @Test
    @Order(6)
    @DisplayName("Test 6: Verify null notification type throws exception")
    void testNullNotificationType() {
        System.out.println("\n=== Test 6: Verify Null Notification Type Exception ===");

        // Assert that an IllegalArgumentException is thrown for null
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            NotificationFactory.createNotification(null);
        });

        // Verify the exception message
        assertNotNull(exception.getMessage(), "Exception should have a message");
        assertTrue(exception.getMessage().contains("cannot be null"),
                "Exception message should indicate null not allowed");

        System.out.println("✓ Null notification type test passed");
        System.out.println("  Exception: " + exception.getMessage());
    }

    // ============ Test Case 7: Empty Notification Type ============
    @ParameterizedTest
    @NullAndEmptySource
    @Order(7)
    @DisplayName("Test 7: Verify empty notification type throws exception")
    void testEmptyNotificationType(String type) {
        System.out.println("\n=== Test 7: Verify Empty Notification Type Exception ===");

        // Assert that an IllegalArgumentException is thrown for empty string
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            NotificationFactory.createNotification(type);
        });

        // Verify the exception message
        assertNotNull(exception.getMessage(), "Exception should have a message");
        assertTrue(exception.getMessage().contains("cannot be null"),
                "Exception message should indicate empty not allowed");

        System.out.println("✓ Empty notification type test passed");
        System.out.println("  Exception: " + exception.getMessage());
    }

    // ============ Test Case 8: Case Insensitivity ============
    @Test
    @Order(8)
    @DisplayName("Test 8: Verify case insensitivity")
    void testCaseInsensitiveType() {
        System.out.println("\n=== Test 8: Verify Case Insensitivity ===");

        // Create notifications with different case variations
        Notification notification1 = NotificationFactory.createNotification("email");
        Notification notification2 = NotificationFactory.createNotification("Email");
        Notification notification3 = NotificationFactory.createNotification("EMAIL");
        Notification notification4 = NotificationFactory.createNotification("eMaIl");

        // Assert all are EmailNotification instances
        assertTrue(notification1 instanceof EmailNotification,
                "Lowercase 'email' should create EmailNotification");
        assertTrue(notification2 instanceof EmailNotification,
                "Capitalized 'Email' should create EmailNotification");
        assertTrue(notification3 instanceof EmailNotification,
                "Uppercase 'EMAIL' should create EmailNotification");
        assertTrue(notification4 instanceof EmailNotification,
                "Mixed case 'eMaIl' should create EmailNotification");

        // Verify all have the same class
        assertEquals(notification1.getClass(), notification2.getClass(),
                "All should be same class");
        assertEquals(notification2.getClass(), notification3.getClass(),
                "All should be same class");
        assertEquals(notification3.getClass(), notification4.getClass(),
                "All should be same class");

        // Test SMS case variations
        Notification sms1 = NotificationFactory.createNotification("sms");
        Notification sms2 = NotificationFactory.createNotification("SMS");
        assertTrue(sms1 instanceof SMSNotification, "Lowercase 'sms' should work");
        assertTrue(sms2 instanceof SMSNotification, "Uppercase 'SMS' should work");

        // Test PUSH case variations
        Notification push1 = NotificationFactory.createNotification("push");
        Notification push2 = NotificationFactory.createNotification("PUSH");
        assertTrue(push1 instanceof PushNotification, "Lowercase 'push' should work");
        assertTrue(push2 instanceof PushNotification, "Uppercase 'PUSH' should work");

        System.out.println("✓ Case insensitivity test passed");
        System.out.println("  All case variations returned correct notification types");
    }

    // ============ Test Case 9: Notification Send Functionality ============
    @Test
    @Order(9)
    @DisplayName("Test 9: Verify notification send functionality")
    void testNotificationSend() {
        System.out.println("\n=== Test 9: Verify Notification Send Functionality ===");

        // Test each notification type's send method
        Notification email = NotificationFactory.createNotification("EMAIL");
        Notification sms = NotificationFactory.createNotification("SMS");
        Notification push = NotificationFactory.createNotification("PUSH");

        // Just verify the method exists and doesn't throw exception
        assertDoesNotThrow(() -> email.send("Test email message"),
                "Email send should not throw exception");
        assertDoesNotThrow(() -> sms.send("Test SMS message"),
                "SMS send should not throw exception");
        assertDoesNotThrow(() -> push.send("Test push message"),
                "Push send should not throw exception");

        // Verify with null message
        assertThrows(IllegalArgumentException.class, () -> {
            email.send(null);
        }, "Email send should throw exception for null message");

        assertThrows(IllegalArgumentException.class, () -> {
            sms.send(null);
        }, "SMS send should throw exception for null message");

        assertThrows(IllegalArgumentException.class, () -> {
            push.send(null);
        }, "Push send should throw exception for null message");

        // Verify with empty message
        assertThrows(IllegalArgumentException.class, () -> {
            email.send("");
        }, "Email send should throw exception for empty message");

        System.out.println("✓ Notification send functionality test passed");
        System.out.println("  All notification types can send messages");
        System.out.println("  Validation works for null and empty messages");
    }

    // ============ Test Case 10: Factory Returns Correct Types ============
    @Test
    @Order(10)
    @DisplayName("Test 10: Verify factory returns correct types")
    void testFactoryReturnsCorrectTypes() {
        System.out.println("\n=== Test 10: Verify Factory Returns Correct Types ===");

        // Test all supported types
        Notification email = NotificationFactory.createNotification("EMAIL");
        Notification sms = NotificationFactory.createNotification("SMS");
        Notification push = NotificationFactory.createNotification("PUSH");

        // Verify types using instanceof
        assertTrue(email instanceof EmailNotification, "EMAIL should return EmailNotification");
        assertTrue(sms instanceof SMSNotification, "SMS should return SMSNotification");
        assertTrue(push instanceof PushNotification, "PUSH should return PushNotification");

        // Verify using getClass()
        assertEquals(EmailNotification.class, email.getClass(), "Class should be EmailNotification");
        assertEquals(SMSNotification.class, sms.getClass(), "Class should be SMSNotification");
        assertEquals(PushNotification.class, push.getClass(), "Class should be PushNotification");

        // Verify using getType() default method
        assertEquals("Email", email.getType(), "Type should be Email");
        assertEquals("SMS", sms.getType(), "Type should be SMS");
        assertEquals("Push", push.getType(), "Type should be Push");

        System.out.println("✓ Factory returns correct types test passed");
        System.out.println("  All notifications are of correct types");
    }

    // ============ Test Case 11: Supported Types List ============
    @Test
    @Order(11)
    @DisplayName("Test 11: Verify supported types list")
    void testSupportedTypesList() {
        System.out.println("\n=== Test 11: Verify Supported Types List ===");

        String[] supportedTypes = NotificationFactory.getSupportedTypes();

        // Verify array is not null
        assertNotNull(supportedTypes, "Supported types array should not be null");

        // Verify at least 3 types are supported
        assertTrue(supportedTypes.length >= 3,
                "At least 3 notification types should be supported");

        // Convert to list for easier testing
        java.util.List<String> typesList = java.util.Arrays.asList(supportedTypes);

        // Verify all required types are present
        assertTrue(typesList.contains("EMAIL"), "EMAIL should be in supported types");
        assertTrue(typesList.contains("SMS"), "SMS should be in supported types");
        assertTrue(typesList.contains("PUSH"), "PUSH should be in supported types");

        System.out.println("✓ Supported types list test passed");
        System.out.println("  Supported types: " + String.join(", ", supportedTypes));
    }

    // ============ Test Case 12: Type Support Check ============
    @Test
    @Order(12)
    @DisplayName("Test 12: Verify type support check")
    void testTypeSupportCheck() {
        System.out.println("\n=== Test 12: Verify Type Support Check ===");

        // Test valid types
        assertTrue(NotificationFactory.isSupported("EMAIL"), "EMAIL should be supported");
        assertTrue(NotificationFactory.isSupported("SMS"), "SMS should be supported");
        assertTrue(NotificationFactory.isSupported("PUSH"), "PUSH should be supported");

        // Test case insensitivity
        assertTrue(NotificationFactory.isSupported("email"), "Lowercase email should be supported");
        assertTrue(NotificationFactory.isSupported("Email"), "Capitalized Email should be supported");
        assertTrue(NotificationFactory.isSupported("eMaIl"), "Mixed case should be supported");

        // Test invalid types
        assertFalse(NotificationFactory.isSupported("INVALID"), "INVALID should not be supported");
        assertFalse(NotificationFactory.isSupported("WHATSAPP"), "WHATSAPP should not be supported");
        assertFalse(NotificationFactory.isSupported(""), "Empty string should not be supported");
        assertFalse(NotificationFactory.isSupported(null), "Null should not be supported");

        // Test with whitespace
        assertTrue(NotificationFactory.isSupported("  EMAIL  "), "EMAIL with whitespace should be supported");

        System.out.println("✓ Type support check test passed");
        System.out.println("  Support validation works correctly");
    }

    // ============ Test Case 13: Configured Notification Creation ============
    @Test
    @Order(13)
    @DisplayName("Test 13: Verify configured notification creation")
    void testConfiguredNotificationCreation() {
        System.out.println("\n=== Test 13: Verify Configured Notification Creation ===");

        // Test email with configuration
        Map<String, Object> emailConfig = new HashMap<>();
        emailConfig.put("priority", true);
        Notification email = NotificationFactory.createNotification("EMAIL", emailConfig);
        assertNotNull(email, "Configured email should not be null");
        assertTrue(email instanceof EmailNotification, "Should be EmailNotification");

        // Test SMS with configuration
        Map<String, Object> smsConfig = new HashMap<>();
        smsConfig.put("senderId", "COLLEGE");
        Notification sms = NotificationFactory.createNotification("SMS", smsConfig);
        assertNotNull(sms, "Configured SMS should not be null");
        assertTrue(sms instanceof SMSNotification, "Should be SMSNotification");

        // Test PUSH with configuration
        Map<String, Object> pushConfig = new HashMap<>();
        pushConfig.put("deviceToken", "abc123");
        Notification push = NotificationFactory.createNotification("PUSH", pushConfig);
        assertNotNull(push, "Configured push should not be null");
        assertTrue(push instanceof PushNotification, "Should be PushNotification");

        // Test with null configuration
        Notification defaultEmail = NotificationFactory.createNotification("EMAIL", null);
        assertNotNull(defaultEmail, "Email with null config should not be null");
        assertTrue(defaultEmail instanceof EmailNotification, "Should be EmailNotification");

        System.out.println("✓ Configured notification creation test passed");
        System.out.println("  All configured notifications created successfully");
    }

    // ============ Test Case 14: Bulk Notification Sending ============
    @Test
    @Order(14)
    @DisplayName("Test 14: Verify bulk notification sending")
    void testBulkNotificationSending() {
        System.out.println("\n=== Test 14: Verify Bulk Notification Sending ===");

        // Test bulk email
        String[] messages = {
                "Message 1",
                "Message 2",
                "Message 3"
        };

        assertDoesNotThrow(() -> {
            service.sendBulkNotification("EMAIL", messages);
        }, "Bulk email should not throw exception");

        // Test bulk SMS
        assertDoesNotThrow(() -> {
            service.sendBulkNotification("SMS", messages);
        }, "Bulk SMS should not throw exception");

        // Test bulk PUSH
        assertDoesNotThrow(() -> {
            service.sendBulkNotification("PUSH", messages);
        }, "Bulk push should not throw exception");

        // Test with empty array
        assertDoesNotThrow(() -> {
            service.sendBulkNotification("EMAIL", new String[0]);
        }, "Bulk with empty array should not throw exception");

        // Test with invalid type
        assertThrows(IllegalArgumentException.class, () -> {
            service.sendBulkNotification("INVALID", messages);
        }, "Bulk with invalid type should throw exception");

        System.out.println("✓ Bulk notification sending test passed");
        System.out.println("  All bulk operations completed successfully");
    }

    // ============ Test Case 15: Notification Interface Methods ============
    @Test
    @Order(15)
    @DisplayName("Test 15: Verify notification interface methods")
    void testNotificationInterfaceMethods() {
        System.out.println("\n=== Test 15: Verify Notification Interface Methods ===");

        // Test default getType() method
        assertEquals("Email", emailNotification.getType(),
                "Email getType should return 'Email'");
        assertEquals("SMS", smsNotification.getType(),
                "SMS getType should return 'SMS'");
        assertEquals("Push", pushNotification.getType(),
                "Push getType should return 'Push'");

        // Test send method exists and is callable
        assertDoesNotThrow(() -> {
            emailNotification.send("Test");
        }, "Email send should be callable");

        assertDoesNotThrow(() -> {
            smsNotification.send("Test");
        }, "SMS send should be callable");

        assertDoesNotThrow(() -> {
            pushNotification.send("Test");
        }, "Push send should be callable");

        // Test EmailNotification specific methods
        if (emailNotification instanceof EmailNotification) {
            EmailNotification email = (EmailNotification) emailNotification;
            assertDoesNotThrow(() -> email.setPriority(true),
                    "Email setPriority should be callable");
        }

        // Test SMSNotification specific methods
        if (smsNotification instanceof SMSNotification) {
            SMSNotification sms = (SMSNotification) smsNotification;
            assertDoesNotThrow(() -> sms.setSenderId("TEST"),
                    "SMS setSenderId should be callable");
        }

        // Test PushNotification specific methods
        if (pushNotification instanceof PushNotification) {
            PushNotification push = (PushNotification) pushNotification;
            assertDoesNotThrow(() -> push.setDeviceToken("TEST"),
                    "Push setDeviceToken should be callable");
            String[] devices = push.getSupportedDevices();
            assertNotNull(devices, "Supported devices should not be null");
            assertTrue(devices.length > 0, "Should have at least one supported device");
        }

        System.out.println("✓ Notification interface methods test passed");
        System.out.println("  All interface methods work correctly");
    }

    // ============ Test Case 16: Thread Safety ============
    @Test
    @Order(16)
    @DisplayName("Test 16: Verify factory thread safety")
    void testFactoryThreadSafety() throws InterruptedException {
        System.out.println("\n=== Test 16: Verify Factory Thread Safety ===");

        final Notification[] notifications = new Notification[10];
        Thread[] threads = new Thread[10];

        // Create multiple threads trying to create notifications
        for (int i = 0; i < 10; i++) {
            final int index = i;
            threads[i] = new Thread(() -> {
                notifications[index] = NotificationFactory.createNotification("EMAIL");
            });
        }

        // Start all threads
        for (Thread thread : threads) {
            thread.start();
        }

        // Wait for all threads to complete
        for (Thread thread : threads) {
            thread.join();
        }

        // Verify all notifications are created and are of correct type
        for (int i = 0; i < notifications.length; i++) {
            assertNotNull(notifications[i], "Notification " + i + " should not be null");
            assertTrue(notifications[i] instanceof EmailNotification,
                    "Notification " + i + " should be EmailNotification");
        }

        System.out.println("✓ Factory thread safety test passed");
        System.out.println("  All " + notifications.length + " threads created notifications successfully");
    }

    // ============ Test Case 17: Parameterized Test for All Types ============
    @ParameterizedTest
    @ValueSource(strings = {"EMAIL", "SMS", "PUSH"})
    @Order(17)
    @DisplayName("Test 17: Verify all notification types with parameterized test")
    void testAllNotificationTypes(String type) {
        System.out.println("\n=== Test 17: Parameterized Test for Type: " + type + " ===");

        Notification notification = NotificationFactory.createNotification(type);

        // Verify notification is created
        assertNotNull(notification, type + " notification should not be null");

        // Verify correct type based on input
        if (type.equalsIgnoreCase("EMAIL")) {
            assertTrue(notification instanceof EmailNotification,
                    "Should be EmailNotification");
        } else if (type.equalsIgnoreCase("SMS")) {
            assertTrue(notification instanceof SMSNotification,
                    "Should be SMSNotification");
        } else if (type.equalsIgnoreCase("PUSH")) {
            assertTrue(notification instanceof PushNotification,
                    "Should be PushNotification");
        }

        // Verify notification can send message
        assertDoesNotThrow(() -> {
            notification.send("Test message for " + type);
        }, type + " should be able to send messages");

        System.out.println("✓ " + type + " notification test passed");
    }
}