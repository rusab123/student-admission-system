package builder;

/**
 * BuilderGoodDemo Class
 * Demonstrates the benefits of using Builder Pattern.
 *
 * Benefits demonstrated:
 * 1. Clean and readable code
 * 2. Method chaining (fluent interface)
 * 3. Optional parameters handled elegantly
 * 4. Built-in validation
 * 5. Easy to maintain
 * 6. Self-documenting code
 */
public class BuilderGoodDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("           BUILDER PATTERN - GOOD DESIGN DEMO             ");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n📋 Benefits of Builder Pattern:");
        System.out.println("  ✅ Clean and readable code");
        System.out.println("  ✅ Method chaining (fluent interface)");
        System.out.println("  ✅ Optional parameters with defaults");
        System.out.println("  ✅ Built-in validation");
        System.out.println("  ✅ Easy to maintain");
        System.out.println("  ✅ Self-documenting code");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n🟢 DEMONSTRATING GOOD DESIGN:");
        System.out.println("─────────────────────────────────────────────────────────");

        // Example 1: Creating a student with all fields
        System.out.println("\n1️⃣ CREATING STUDENT WITH ALL FIELDS:");
        System.out.println("   Using method chaining with clear parameter names:");

        Student student1 = new Student.StudentBuilder()
                .setStudentId(101)
                .setName("Ram")
                .setEmail("ram@gmail.com")
                .setPhoneNumber("9800000000")
                .setDepartment("BCA")
                .setSemester(5)
                .setAddress("Kathmandu")
                .setGuardianName("Hari")
                .build();

        System.out.println("✅ Student created successfully:");
        System.out.println("   " + student1);

        // Example 2: Creating a student with only required fields
        System.out.println("\n2️⃣ CREATING STUDENT WITH ONLY REQUIRED FIELDS:");
        System.out.println("   Optional fields automatically get default values:");

        Student student2 = new Student.StudentBuilder()
                .setStudentId(102)
                .setName("Sita")
                .build();

        System.out.println("✅ Minimal student created:");
        System.out.println("   " + student2);
        System.out.println("   Note: Optional fields have default values");

        // Example 3: Creating a student with some optional fields
        System.out.println("\n3️⃣ CREATING STUDENT WITH SOME OPTIONAL FIELDS:");
        System.out.println("   Only specify the fields you need:");

        Student student3 = new Student.StudentBuilder()
                .setStudentId(103)
                .setName("Gopal")
                .setEmail("gopal@gmail.com")
                .setDepartment("BBA")
                .setSemester(3)
                .build();

        System.out.println("✅ Student with partial fields created:");
        System.out.println("   " + student3);
        System.out.println("   Note: Only email and department were specified");

        // Example 4: Demonstrating readability
        System.out.println("\n4️⃣ DEMONSTRATING READABILITY:");
        System.out.println("✅ Compare the two approaches:");
        System.out.println("   ❌ Bad: new StudentBad(101, \"Ram\", \"ram@gmail.com\", \"9800000000\", \"BCA\", 5, \"Kathmandu\", \"Hari\")");
        System.out.println("   ✅ Good: new Student.StudentBuilder()");
        System.out.println("            .setStudentId(101)");
        System.out.println("            .setName(\"Ram\")");
        System.out.println("            .setEmail(\"ram@gmail.com\")");
        System.out.println("            .setPhoneNumber(\"9800000000\")");
        System.out.println("            .setDepartment(\"BCA\")");
        System.out.println("            .setSemester(5)");
        System.out.println("            .setAddress(\"Kathmandu\")");
        System.out.println("            .setGuardianName(\"Hari\")");
        System.out.println("            .build()");
        System.out.println("   The builder approach is self-documenting!");

        // Example 5: Demonstrating validation
        System.out.println("\n5️⃣ DEMONSTRATING VALIDATION:");
        System.out.println("   Builder includes built-in validation:");

        try {
            Student student4 = new Student.StudentBuilder()
                    .setStudentId(-1)  // Invalid ID
                    .setName("Test")
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation caught error: " + e.getMessage());
        }

        try {
            Student student5 = new Student.StudentBuilder()
                    .setStudentId(104)
                    .setName("")  // Empty name
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation caught error: " + e.getMessage());
        }

        try {
            Student student6 = new Student.StudentBuilder()
                    .setStudentId(105)
                    .setName("Test")
                    .setSemester(9)  // Invalid semester
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Validation caught error: " + e.getMessage());
        }

        // Example 6: Demonstrating flexibility
        System.out.println("\n6️⃣ DEMONSTRATING FLEXIBILITY:");
        System.out.println("✅ Easy to add new fields without breaking existing code:");
        System.out.println("   - Just add a new setter method in builder");
        System.out.println("   - Add a new final field in Student");
        System.out.println("   - Existing code continues to work");
        System.out.println("   - No need to modify existing constructor calls!");

        // Example 7: Different combinations
        System.out.println("\n7️⃣ DIFFERENT COMBINATIONS:");
        System.out.println("   Multiple students with different field combinations:");

        Student[] students = {
                new Student.StudentBuilder()
                        .setStudentId(201)
                        .setName("Hari")
                        .setEmail("hari@gmail.com")
                        .setPhoneNumber("9812345678")
                        .build(),

                new Student.StudentBuilder()
                        .setStudentId(202)
                        .setName("Gita")
                        .setDepartment("BBS")
                        .setGuardianName("Ram")
                        .build(),

                new Student.StudentBuilder()
                        .setStudentId(203)
                        .setName("Krishna")
                        .setSemester(7)
                        .setAddress("Butwal")
                        .build()
        };

        for (int i = 0; i < students.length; i++) {
            System.out.println("   Student " + (i + 1) + ": " + students[i]);
        }

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("BENEFITS SUMMARY:");
        System.out.println("  ✅ Clean, readable, self-documenting code");
        System.out.println("  ✅ Flexible optional parameters");
        System.out.println("  ✅ Built-in validation");
        System.out.println("  ✅ Easy to maintain and extend");
        System.out.println("  ✅ Immutable objects (thread-safe)");
        System.out.println("  ✅ No telescoping constructors");
        System.out.println("  ✅ Method chaining for fluent interface");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}