package state;

import state.impl.SubmittedState;

public class AdmissionContext {
    private AdmissionState currentState;
    private String studentId;
    private String studentName;

    public AdmissionContext(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.currentState = new SubmittedState();
        System.out.println("\n📝 Admission Process Started for: " + studentName + " (" + studentId + ")");
        System.out.println("Initial Status: " + currentState.getStateName());
    }

    public void setState(AdmissionState state) {
        this.currentState = state;
        System.out.println("Status: " + state.getStateName());
        System.out.println("Description: " + state.getDescription());
    }

    public void process() {
        System.out.println("\n🔄 Processing application for: " + studentName + " (" + studentId + ")");
        System.out.println("Current Status: " + currentState.getStateName());
        currentState.handle(this);
    }

    public void reject() {
        System.out.println("\n❌ Rejecting application for: " + studentName + " (" + studentId + ")");
        currentState.reject(this);
    }

    public AdmissionState getCurrentState() {
        return currentState;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }
}