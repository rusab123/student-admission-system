package state;

public interface AdmissionState {
    void handle(AdmissionContext context);
    void reject(AdmissionContext context);
    String getStateName();
    String getDescription();
}