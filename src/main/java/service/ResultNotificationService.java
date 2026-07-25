package service;

import observer.ResultPublisher;
import observer.impl.*;

public class ResultNotificationService {
    private ResultPublisher resultPublisher;

    public ResultNotificationService() {
        this.resultPublisher = new ResultPublisher();
    }

    public void registerStudent(String studentId, String name) {
        resultPublisher.attach(new StudentObserver(studentId, name));
    }

    public void registerParent(String parentId, String parentName, String studentName) {
        resultPublisher.attach(new ParentObserver(parentId, parentName, studentName));
    }

    public void registerDepartment(String departmentId, String departmentName) {
        resultPublisher.attach(new DepartmentObserver(departmentId, departmentName));
    }

    public void publishResults(String subject, String result) {
        resultPublisher.publishResult(subject, result);
    }
}