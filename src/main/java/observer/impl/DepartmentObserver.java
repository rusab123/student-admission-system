package observer.impl;

import observer.Observer;

public class DepartmentObserver implements Observer {
    private String departmentId;
    private String departmentName;

    public DepartmentObserver(String departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    @Override
    public void update(String message) {
        System.out.println("📧 [DEPARTMENT] " + departmentName + " received: " + message);
        System.out.println("   📊 Department dashboard updated");
        System.out.println("   📈 Performance analytics generated");
    }

    @Override
    public String getObserverName() {
        return "Department: " + departmentName;
    }
}