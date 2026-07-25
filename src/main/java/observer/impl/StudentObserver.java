package observer.impl;

import observer.Observer;

public class StudentObserver implements Observer {
    private String studentId;
    private String name;

    public StudentObserver(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println("📧 [STUDENT] " + name + " (" + studentId + ") received: " + message);
        System.out.println("   📱 Student notification sent to mobile");
        System.out.println("   📧 Email notification sent to student email");
    }

    @Override
    public String getObserverName() {
        return "Student: " + name;
    }
}