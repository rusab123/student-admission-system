package observer.impl;

import observer.Observer;

public class ParentObserver implements Observer {
    private String parentId;
    private String parentName;
    private String studentName;

    public ParentObserver(String parentId, String parentName, String studentName) {
        this.parentId = parentId;
        this.parentName = parentName;
        this.studentName = studentName;
    }

    @Override
    public void update(String message) {
        System.out.println("📧 [PARENT] " + parentName + " (Parent of " + studentName + ") received: " + message);
        System.out.println("   📱 SMS notification sent to parent");
        System.out.println("   📧 Email notification sent to parent email");
    }

    @Override
    public String getObserverName() {
        return "Parent: " + parentName;
    }
}