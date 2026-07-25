package state.impl;

import state.AdmissionContext;
import state.AdmissionState;

public class RejectedState implements AdmissionState {

    @Override
    public void handle(AdmissionContext context) {
        System.out.println("   ❌ Application rejected");
        System.out.println("   Cannot process rejected application");
    }

    @Override
    public void reject(AdmissionContext context) {
        System.out.println("   ❌ Application already rejected");
        System.out.println("   No further action possible");
    }

    @Override
    public String getStateName() {
        return "REJECTED";
    }

    @Override
    public String getDescription() {
        return "Application rejected - no further processing";
    }
}