package builder;

/**
 * BuilderBadDemo Class
 * Demonstrates the problems with long constructors.
 *
 * Problems demonstrated:
 * 1. Long constructor with 8 parameters
 * 2. Parameter order confusion
 * 3. Hard to read
 * 4. Easy to make mistakes
 */
public class BuilderBadDemo {

    public static void main(String[] args) {
        System.out.println("═══════════════════════════════════════════════════════════");
        System.out.println("           BUILDER PATTERN - BAD DESIGN DEMO              ");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n📋 Problems with Long Constructor:");
        System.out.println("  1. Constructor has 8 parameters");
        System.out.println("  2. Parameter order is confusing");
        System.out.println("  3. Easy to make mistakes");
        System.out.println("  4. Not self-documenting");
        System.out.println("  5. Hard to maintain");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n🔴 DEMONSTRATING BAD DESIGN:");
        System.out.println("─────────────────────────────────────────────────────────");

        // Example 1: Correct order (hard to read)
        System.out.println("\n1️⃣ CREATING STUDENT WITH CORRECT ORDER:");
        StudentBad student1 = new StudentBad(
                101,                    // studentId
                "Ram",                  // name
                "ram@gmail.com",        // email
                "9800000000",           // phoneNumber
                "BCA",                  // department
                5,                      // semester
                "Kathmandu",            // address
                "Hari"                  // guardianName
        );
        System.out.println("✅ Student created successfully:");
        System.out.println("   " + student1);

        // Example 2: Wrong order - easy to make mistakes!
        System.out.println("\n2️⃣ DEMONSTRATING COMMON MISTAKES:");
        System.out.println("❌ Common mistake: Swapping parameters");
        System.out.println("   Problem: The following creates a student with");
        System.out.println("   - Wrong email and phone number order");
        System.out.println("   - Wrong semester and address order");

        StudentBad student2 = new StudentBad(
                102,                    // studentId ✓
                "Sita",                 // name ✓
                "9800000000",           // email ❌ (should be email, but phone number is passed)
                "sita@gmail.com",       // phoneNumber ❌ (should be phone, but email is passed)
                "BSc",                  // department ✓
                3,                      // semester ✓
                "Pokhara",              // address ✓
                "Gita"                  // guardianName ✓
        );
        System.out.println("❌ Student created with swapped parameters:");
        System.out.println("   " + student2);
        System.out.println("   Note: Email and phone are swapped!");

        // Example 3: Another common mistake - FIXED VERSION
        System.out.println("\n3️⃣ ANOTHER COMMON MISTAKE:");
        System.out.println("❌ Problem: Forgetting parameter order");
        System.out.println("   Note: The commented code shows what would happen if you try");
        System.out.println("   to pass a String where an int is expected - COMPILE ERROR!");

        // THIS WOULD CAUSE A COMPILE ERROR - Commented out to show the problem
        /*
        StudentBad student3 = new StudentBad(
            103,                    // studentId ✓
            "Gopal",                // name ✓
            "gopal@gmail.com",      // email ✓
            "9812345678",           // phoneNumber ✓
            "BBA",                  // department ✓
            "Lalitpur",             // semester ❌ (should be int, but string passed - COMPILE ERROR)
            2,                      // address ❌ (should be string, but int passed)
            "Sita"                  // guardianName ✓
        );
        */

        System.out.println("   ❌ Compile Error: incompatible types: java.lang.String cannot be converted to int");
        System.out.println("   ❌ This happens when you pass a String where an int is expected");
        System.out.println("   ❌ The constructor expects: int studentId, String name, String email, String phoneNumber, String department, int semester, String address, String guardianName");

        // Example 4: Show how hard it is to understand
        System.out.println("\n4️⃣ READABILITY PROBLEM:");
        System.out.println("❌ Can you easily tell what each parameter means?");
        System.out.println("   new StudentBad(101, \"Ram\", \"ram@gmail.com\", \"9800000000\", \"BCA\", 5, \"Kathmandu\", \"Hari\")");
        System.out.println("   Without looking at the constructor, it's hard to know!");
        System.out.println("   Is 5 the semester or something else?");
        System.out.println("   Is \"Kathmandu\" the address or the department?");

        // Example 5: Show the correct way to understand parameters
        System.out.println("\n5️⃣ CORRECT PARAMETER ORDER (Documentation needed):");
        System.out.println("   new StudentBad(");
        System.out.println("       studentId,      // int - Student ID");
        System.out.println("       name,           // String - Student Name");
        System.out.println("       email,          // String - Email Address");
        System.out.println("       phoneNumber,    // String - Phone Number");
        System.out.println("       department,     // String - Department");
        System.out.println("       semester,       // int - Semester (1-8)");
        System.out.println("       address,        // String - Address");
        System.out.println("       guardianName    // String - Guardian Name");
        System.out.println("   )");

        System.out.println("\n6️⃣ TELESCOPING CONSTRUCTOR ANTI-PATTERN:");
        System.out.println("❌ What if we want optional fields?");
        System.out.println("   We would need multiple constructors:");
        System.out.println("   - StudentBad(int, String)");
        System.out.println("   - StudentBad(int, String, String)");
        System.out.println("   - StudentBad(int, String, String, String)");
        System.out.println("   - StudentBad(int, String, String, String, String)");
        System.out.println("   - ... and so on");
        System.out.println("   This is the telescoping constructor anti-pattern!");
        System.out.println("   It leads to:");
        System.out.println("   ❌ Many constructors to maintain");
        System.out.println("   ❌ Confusing which constructor to use");
        System.out.println("   ❌ Easy to pass wrong parameters");
        System.out.println("   ❌ Hard to add new fields");

        System.out.println("\n7️⃣ TYPE SAFETY PROBLEMS:");
        System.out.println("❌ The constructor doesn't enforce type safety at call time:");
        System.out.println("   - Both email and phoneNumber are Strings");
        System.out.println("   - You can swap them accidentally");
        System.out.println("   - The compiler won't catch this error!");
        System.out.println("   - Only runtime errors will reveal the mistake");

        System.out.println("\n═══════════════════════════════════════════════════════════");
        System.out.println("PROBLEMS SUMMARY:");
        System.out.println("  ❌ Constructor with 8 parameters");
        System.out.println("  ❌ Parameter order confusion");
        System.out.println("  ❌ Easy to make mistakes");
        System.out.println("  ❌ Not self-documenting");
        System.out.println("  ❌ Hard to maintain");
        System.out.println("  ❌ No validation");
        System.out.println("  ❌ Limited flexibility for optional fields");
        System.out.println("  ❌ Type safety issues (same type parameters)");
        System.out.println("  ❌ Telescoping constructor anti-pattern");
        System.out.println("═══════════════════════════════════════════════════════════");

        System.out.println("\n💡 SOLUTION: Use the Builder Pattern!");
        System.out.println("   See BuilderGoodDemo.java for the solution");
        System.out.println("═══════════════════════════════════════════════════════════");
    }
}