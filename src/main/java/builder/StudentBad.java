package builder;

/**
 * StudentBad Class
 * This is the bad design with a long constructor with 8 parameters.
 *
 * Problems:
 * 1. Constructor with too many parameters (8 parameters)
 * 2. Parameter order is confusing and error-prone
 * 3. No validation for parameters
 * 4. Hard to read and understand
 * 5. Difficult to maintain
 * 6. No flexibility for optional parameters
 * 7. Violates Clean Code principles
 * 8. Type safety issues (multiple String parameters)
 */
public class StudentBad {
    // All fields are private
    private int studentId;
    private String name;
    private String email;
    private String phoneNumber;
    private String department;
    private int semester;
    private String address;
    private String guardianName;

    /**
     * Constructor with 8 parameters - BAD DESIGN
     *
     * Problems with this constructor:
     * 1. Too many parameters (8) - violates clean code
     * 2. Order matters - easy to mix up
     * 3. No validation
     * 4. Not self-documenting
     * 5. Hard to add new fields
     * 6. Telescoping constructor anti-pattern
     * 7. Multiple String parameters - easy to swap
     */
    public StudentBad(
            int studentId,
            String name,
            String email,
            String phoneNumber,
            String department,
            int semester,
            String address,
            String guardianName
    ) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.semester = semester;
        this.address = address;
        this.guardianName = guardianName;
    }

    // Getters
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDepartment() { return department; }
    public int getSemester() { return semester; }
    public String getAddress() { return address; }
    public String getGuardianName() { return guardianName; }

    @Override
    public String toString() {
        return "StudentBad{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", department='" + department + '\'' +
                ", semester=" + semester +
                ", address='" + address + '\'' +
                ", guardianName='" + guardianName + '\'' +
                '}';
    }
}