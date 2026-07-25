package proxy;

import java.util.HashMap;
import java.util.Map;

/**
 * StudentRecordImpl - Real Subject in Proxy Pattern
 */
public class StudentRecordImpl implements StudentRecord {

    private Map<String, Map<String, String>> studentData;

    public StudentRecordImpl() {
        this.studentData = new HashMap<>();
        initializeData();
    }

    private void initializeData() {
        Map<String, String> student1 = new HashMap<>();
        student1.put("name", "John Doe");
        student1.put("department", "Computer Science");
        student1.put("semester", "1");
        student1.put("marks", "A+ in all subjects");
        student1.put("attendance", "95%");
        studentData.put("STU001", student1);

        Map<String, String> student2 = new HashMap<>();
        student2.put("name", "Jane Smith");
        student2.put("department", "Business Administration");
        student2.put("semester", "2");
        student2.put("marks", "A in all subjects");
        student2.put("attendance", "90%");
        studentData.put("STU002", student2);
    }

    @Override
    public String getMarks(String studentId) {
        if (studentData.containsKey(studentId)) {
            return studentData.get(studentId).get("marks");
        }
        return "Student not found: " + studentId;
    }

    @Override
    public String getStudentInfo(String studentId) {
        if (studentData.containsKey(studentId)) {
            Map<String, String> info = studentData.get(studentId);
            return "Student: " + info.get("name") +
                    ", Department: " + info.get("department") +
                    ", Semester: " + info.get("semester") +
                    ", Attendance: " + info.get("attendance");
        }
        return "Student not found: " + studentId;
    }

    @Override
    public String getAttendance(String studentId) {
        if (studentData.containsKey(studentId)) {
            return studentData.get(studentId).get("attendance");
        }
        return "Student not found: " + studentId;
    }
}