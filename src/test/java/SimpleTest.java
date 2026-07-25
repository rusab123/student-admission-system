import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleTest {

    @Test
    @DisplayName("Test JUnit is working")
    void testJUnitWorking() {
        assertTrue(true);
        assertEquals(1, 1);
        assertNotNull("Hello");
    }
}