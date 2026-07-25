package facade;

import builder.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RegistrationFacadeTest {

    private RegistrationFacade facade;

    @BeforeEach
    void setUp() {
        facade = new RegistrationFacade();
    }

    @Test
    @Order(1)
    @DisplayName("Test 1: Verify Facade object is created")
    void testFacadeCreation() {
        System.out.println("\n=== Test 1: Verify Facade Object Creation ===");

        assertNotNull(facade, "Facade should not be null");
        assertNotNull(facade.getNotificationService(), "Notification service should not be null");

        System.out.println("✓ Facade created successfully");
    }

    @Test
    @Order(2)
    @DisplayName("Test 2: Verify student registration works")
    void testStudentRegistration() {
        System.out.println("\n=== Test 2: Verify Student Registration ===");

        Student student = facade.registerStudent(
                "Test Student",
                "test@email.com",
                "9800000000",
                "Computer Science",
                1,
                "Kathmandu",
                "Test Guardian"
        );

        assertNotNull(student, "Student should not be null");
        assertTrue(student.getStudentId() > 0, "Student ID should be positive");
        assertEquals("Test Student", student.getName());
        assertEquals("test@email.com", student.getEmail());
        assertEquals("9800000000", student.getPhoneNumber());
        assertEquals("Computer Science", student.getDepartment());
        assertEquals(1, student.getSemester());

        System.out.println("✓ Student registered successfully: ID=" + student.getStudentId());
    }

    @Test
    @Order(3)
    @DisplayName("Test 3: Verify registration status check")
    void testRegistrationStatus() {
        System.out.println("\n=== Test 3: Verify Registration Status ===");

        boolean isOpen = facade.isRegistrationOpen();
        assertTrue(isOpen, "Registration should be open");

        System.out.println("✓ Registration status: " + (isOpen ? "OPEN" : "CLOSED"));
    }

    @Test
    @Order(4)
    @DisplayName("Test 4: Verify multiple student registrations")
    void testMultipleRegistrations() {
        System.out.println("\n=== Test 4: Verify Multiple Registrations ===");

        Student student1 = facade.registerStudent(
                "Student One",
                "one@email.com",
                "9800000001",
                "IT",
                1,
                "Pokhara",
                "Guardian One"
        );

        Student student2 = facade.registerStudent(
                "Student Two",
                "two@email.com",
                "9800000002",
                "CS",
                2,
                "Lalitpur",
                "Guardian Two"
        );

        assertNotNull(student1);
        assertNotNull(student2);
        assertNotEquals(student1.getStudentId(), student2.getStudentId(),
                "Student IDs should be different");

        System.out.println("✓ Multiple students registered successfully");
        System.out.println("  Student 1 ID: " + student1.getStudentId());
        System.out.println("  Student 2 ID: " + student2.getStudentId());
    }

    @Test
    @Order(5)
    @DisplayName("Test 5: Verify student details retrieval")
    void testStudentDetails() {
        System.out.println("\n=== Test 5: Verify Student Details Retrieval ===");

        Student student = facade.registerStudent(
                "Detail Student",
                "detail@email.com",
                "9800000003",
                "BBA",
                3,
                "Butwal",
                "Detail Guardian"
        );

        String details = facade.getStudentDetails(student.getStudentId());
        assertNotNull(details);
        assertTrue(details.contains(String.valueOf(student.getStudentId())));

        System.out.println("✓ Student details retrieved: " + details);
    }
}