package builder;

/**
 * Student class with Builder Pattern
 *
 * Builder Pattern Benefits:
 * 1. Step-by-step object construction
 * 2. Clear and readable object creation
 * 3. Handles optional parameters elegantly
 * 4. Immutable objects (can be made immutable)
 */
public class Student {

    // Required fields
    private int studentId;
    private String name;
    private String email;
    private String department;
    private int semester;

    // Optional fields
    private String phoneNumber;
    private String address;
    private String guardianName;
    private String admissionDate;
    private double gpa;  // ✅ GPA field added

    // Private constructor - only Builder can create
    private Student() {}

    // ============================================
    // GETTER METHODS
    // ============================================
    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDepartment() { return department; }
    public int getSemester() { return semester; }
    public String getAddress() { return address; }
    public String getGuardianName() { return guardianName; }
    public String getAdmissionDate() { return admissionDate; }
    public double getGpa() { return gpa; }  // ✅ GPA getter added

    // ============================================
    // SETTER METHODS (Optional - if you want mutability)
    // ============================================
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setDepartment(String department) { this.department = department; }
    public void setSemester(int semester) { this.semester = semester; }
    public void setAddress(String address) { this.address = address; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }
    public void setAdmissionDate(String admissionDate) { this.admissionDate = admissionDate; }
    public void setGpa(double gpa) { this.gpa = gpa; }  // ✅ GPA setter added

    @Override
    public String toString() {
        return "Student{id=" + studentId + ", name='" + name + "', department='" + department + "'}";
    }

    // ============================================
    // BUILDER PATTERN - Inner Static Class
    // ============================================
    public static class StudentBuilder {
        private Student student;

        public StudentBuilder() {
            this.student = new Student();
        }

        // ============================================
        // REQUIRED FIELDS (Must be set)
        // ============================================
        public StudentBuilder setStudentId(int studentId) {
            student.studentId = studentId;
            return this;
        }

        public StudentBuilder setName(String name) {
            student.name = name;
            return this;
        }

        public StudentBuilder setEmail(String email) {
            student.email = email;
            return this;
        }

        public StudentBuilder setDepartment(String department) {
            student.department = department;
            return this;
        }

        public StudentBuilder setSemester(int semester) {
            student.semester = semester;
            return this;
        }

        // ============================================
        // OPTIONAL FIELDS (May or may not be set)
        // ============================================
        public StudentBuilder setPhoneNumber(String phoneNumber) {
            student.phoneNumber = phoneNumber;
            return this;
        }

        public StudentBuilder setAddress(String address) {
            student.address = address;
            return this;
        }

        public StudentBuilder setGuardianName(String guardianName) {
            student.guardianName = guardianName;
            return this;
        }

        public StudentBuilder setAdmissionDate(String admissionDate) {
            student.admissionDate = admissionDate;
            return this;
        }

        public StudentBuilder setGpa(double gpa) {  // ✅ GPA setter added to Builder
            student.gpa = gpa;
            return this;
        }

        // ============================================
        // BUILD METHOD - Creates the Student object
        // ============================================
        public Student build() {
            // Validate required fields
            if (student.name == null || student.name.trim().isEmpty()) {
                throw new IllegalStateException("Student name is required");
            }
            if (student.email == null || student.email.trim().isEmpty()) {
                throw new IllegalStateException("Student email is required");
            }
            if (student.department == null || student.department.trim().isEmpty()) {
                throw new IllegalStateException("Student department is required");
            }
            if (student.studentId <= 0) {
                throw new IllegalStateException("Student ID is required and must be positive");
            }
            return student;
        }
    }
}