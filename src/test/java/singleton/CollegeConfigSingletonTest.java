package singleton;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit Test Cases for Singleton Pattern
 *
 * Test Cases:
 * 1. Verify only one instance exists
 * 2. Verify college name is correct
 * 3. Verify system version is correct
 * 4. Verify instance is not null
 * 5. Verify multiple calls return same instance
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CollegeConfigSingletonTest {

    private CollegeConfigSingleton config1;
    private CollegeConfigSingleton config2;

    @BeforeEach
    void setUp() {
        // Get instances for testing
        config1 = CollegeConfigSingleton.getInstance();
        config2 = CollegeConfigSingleton.getInstance();
    }

    @Test
    @Order(1)
    @DisplayName("Test 1: Verify only one instance exists")
    void testSingletonInstance() {
        System.out.println("\n=== Test 1: Verify Singleton Instance ===");

        // Get two instances
        CollegeConfigSingleton instance1 = CollegeConfigSingleton.getInstance();
        CollegeConfigSingleton instance2 = CollegeConfigSingleton.getInstance();

        // Assert that both references point to the same object
        assertSame(instance1, instance2,
                "Both references should point to the same instance");

        // Assert they have the same memory address
        assertEquals(System.identityHashCode(instance1),
                System.identityHashCode(instance2),
                "Memory addresses should be identical");

        System.out.println("✓ Singleton test passed - Only one instance exists");
        System.out.println("  Instance1 hashcode: " + System.identityHashCode(instance1));
        System.out.println("  Instance2 hashcode: " + System.identityHashCode(instance2));
    }

    @Test
    @Order(2)
    @DisplayName("Test 2: Verify college name is correct")
    void testCollegeName() {
        System.out.println("\n=== Test 2: Verify College Name ===");

        CollegeConfigSingleton config = CollegeConfigSingleton.getInstance();
        String collegeName = config.getCollegeName();

        // Assert college name
        assertNotNull(collegeName, "College name should not be null");
        assertEquals("ABC College", collegeName,
                "College name should be 'ABC College'");
        assertTrue(collegeName.contains("ABC"),
                "College name should contain 'ABC'");
        assertFalse(collegeName.isEmpty(),
                "College name should not be empty");

        System.out.println("✓ College name test passed");
        System.out.println("  College Name: " + collegeName);
    }

    @Test
    @Order(3)
    @DisplayName("Test 3: Verify system version is correct")
    void testSystemVersion() {
        System.out.println("\n=== Test 3: Verify System Version ===");

        CollegeConfigSingleton config = CollegeConfigSingleton.getInstance();
        String systemVersion = config.getSystemVersion();

        // Assert system version
        assertNotNull(systemVersion, "System version should not be null");
        assertEquals("1.0", systemVersion,
                "System version should be '1.0'");
        assertTrue(systemVersion.matches("\\d+\\.\\d+"),
                "System version should follow semantic versioning (x.x)");
        assertFalse(systemVersion.isEmpty(),
                "System version should not be empty");

        System.out.println("✓ System version test passed");
        System.out.println("  System Version: " + systemVersion);
    }

    @Test
    @Order(4)
    @DisplayName("Test 4: Verify instance is not null")
    void testInstanceNotNull() {
        System.out.println("\n=== Test 4: Verify Instance Not Null ===");

        CollegeConfigSingleton config = CollegeConfigSingleton.getInstance();

        // Assert instance is not null
        assertNotNull(config, "Singleton instance should not be null");
        assertNotNull(config.getCollegeName(),
                "College name should not be null");
        assertNotNull(config.getSystemVersion(),
                "System version should not be null");

        System.out.println("✓ Instance not null test passed");
        System.out.println("  Instance: " + config.getClass().getSimpleName());
    }

    @Test
    @Order(5)
    @DisplayName("Test 5: Verify multiple getInstance calls return same object")
    void testMultipleGetInstanceCalls() {
        System.out.println("\n=== Test 5: Verify Multiple Calls Return Same Instance ===");

        // Call getInstance multiple times
        CollegeConfigSingleton instance1 = CollegeConfigSingleton.getInstance();
        CollegeConfigSingleton instance2 = CollegeConfigSingleton.getInstance();
        CollegeConfigSingleton instance3 = CollegeConfigSingleton.getInstance();

        // Assert all references point to same object
        assertSame(instance1, instance2,
                "First and second calls should return same instance");
        assertSame(instance2, instance3,
                "Second and third calls should return same instance");
        assertSame(instance1, instance3,
                "First and third calls should return same instance");

        // Verify data consistency across all instances
        assertEquals(instance1.getCollegeName(), instance2.getCollegeName());
        assertEquals(instance2.getSystemVersion(), instance3.getSystemVersion());
        assertEquals(instance1.getCollegeName(), instance3.getCollegeName());

        System.out.println("✓ Multiple calls test passed");
        System.out.println("  All three calls returned the same instance");
        System.out.println("  Hashcode: " + System.identityHashCode(instance1));
    }

    @Test
    @Order(6)
    @DisplayName("Test 6: Verify thread safety (conceptual)")
    void testThreadSafety() throws InterruptedException {
        System.out.println("\n=== Test 6: Verify Thread Safety ===");

        // Create an array to store instances from different threads
        final CollegeConfigSingleton[] instances = new CollegeConfigSingleton[10];
        Thread[] threads = new Thread[10];

        // Create 10 threads that all try to get the instance
        for (int i = 0; i < 10; i++) {
            final int index = i;
            threads[i] = new Thread(() -> {
                instances[index] = CollegeConfigSingleton.getInstance();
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

        // Verify all threads got the same instance
        for (int i = 1; i < instances.length; i++) {
            assertSame(instances[0], instances[i],
                    "All threads should get the same instance");
        }

        System.out.println("✓ Thread safety test passed");
        System.out.println("  All " + instances.length + " threads got the same instance");
        System.out.println("  Hashcode: " + System.identityHashCode(instances[0]));
    }
}
