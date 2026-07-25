package service;

import state.AdmissionContext;

public class AdmissionStatusService {

    public AdmissionContext startAdmission(String studentId, String studentName) {
        return new AdmissionContext(studentId, studentName);
    }

    public void processAdmission(AdmissionContext context) {
        context.process();
    }

    public void rejectAdmission(AdmissionContext context) {
        context.reject();
    }

    public String getCurrentStatus(AdmissionContext context) {
        return context.getCurrentState().getStateName();
    }
}