package builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentBuilderTest {

    @Test
    void testPhoneWithLetters() {
        System.out.println("\n=== TEST: Phone with letters ===");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Student.StudentBuilder()
                    .setStudentId(101)
                    .setName("Ram")
                    .setEmail("ram@gmail.com")
                    .setPhoneNumber("abc123")
                    .build();
        });

        System.out.println("✅ Exception: " + exception.getMessage());
        assertTrue(exception.getMessage().contains("digits"));
    }

    @Test
    void testPhoneTooShort() {
        System.out.println("\n=== TEST: Phone too short ===");

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Student.StudentBuilder()
                    .setStudentId(101)
                    .setName("Ram")
                    .setEmail("ram@gmail.com")
                    .setPhoneNumber("123")
                    .build();
        });

        System.out.println("✅ Exception: " + exception.getMessage());
        assertTrue(exception.getMessage().contains("10 digits"));
    }

    @Test
    void testValidPhone() {
        System.out.println("\n=== TEST: Valid phone ===");

        Student student = new Student.StudentBuilder()
                .setStudentId(101)
                .setName("Ram")
                .setEmail("ram@gmail.com")
                .setPhoneNumber("9800000000")
                .build();

        assertNotNull(student);
        System.out.println("✅ Valid phone accepted");
    }
}
