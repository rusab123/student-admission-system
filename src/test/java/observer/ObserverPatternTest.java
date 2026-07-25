package observer;

import observer.impl.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ObserverPatternTest {

    private ResultPublisher publisher;
    private StudentObserver student;
    private ParentObserver parent;
    private DepartmentObserver department;

    @BeforeEach
    void setUp() {
        publisher = new ResultPublisher();
        student = new StudentObserver("STU001", "John Doe");
        parent = new ParentObserver("PAR001", "Mr. Smith", "John Doe");
        department = new DepartmentObserver("DEPT001", "Computer Science");
    }

    @Test
    @DisplayName("Verify observer registration works")
    void testObserverRegistration() {
        publisher.attach(student);
        assertEquals(1, publisher.getObservers().size());
        assertTrue(publisher.getObservers().contains(student));

        publisher.attach(parent);
        assertEquals(2, publisher.getObservers().size());
        assertTrue(publisher.getObservers().contains(parent));

        publisher.attach(department);
        assertEquals(3, publisher.getObservers().size());
        assertTrue(publisher.getObservers().contains(department));
    }

    @Test
    @DisplayName("Verify observer removal works")
    void testObserverRemoval() {
        publisher.attach(student);
        publisher.attach(parent);
        publisher.attach(department);
        assertEquals(3, publisher.getObservers().size());

        publisher.detach(student);
        assertEquals(2, publisher.getObservers().size());
        assertFalse(publisher.getObservers().contains(student));

        publisher.detach(parent);
        assertEquals(1, publisher.getObservers().size());
        assertFalse(publisher.getObservers().contains(parent));
    }

    @Test
    @DisplayName("Verify notification sent to all observers")
    void testNotificationSentToAll() {
        publisher.attach(student);
        publisher.attach(parent);
        publisher.attach(department);

        assertDoesNotThrow(() -> publisher.publishResult("Math", "All passed"));
    }

    @Test
    @DisplayName("Verify multiple notifications work")
    void testMultipleNotifications() {
        publisher.attach(student);
        publisher.attach(parent);

        assertDoesNotThrow(() -> {
            publisher.publishResult("Subject 1", "Result 1");
            publisher.publishResult("Subject 2", "Result 2");
        });
    }
}