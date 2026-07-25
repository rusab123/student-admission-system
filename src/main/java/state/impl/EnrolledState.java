package state.impl;

import state.AdmissionContext;
import state.AdmissionState;

public class EnrolledState implements AdmissionState {

    @Override
    public void handle(AdmissionContext context) {
        System.out.println("   ✅ Student already enrolled");
        System.out.println("   📋 Generating enrollment confirmation...");
        System.out.println("   🎓 Welcome to Academic College!");
    }

    @Override
    public void reject(AdmissionContext context) {
        System.out.println("   ❌ Cannot reject enrolled student");
        System.out.println("   Student is already enrolled");
    }

    @Override
    public String getStateName() {
        return "ENROLLED";
    }

    @Override
    public String getDescription() {
        return "Student successfully enrolled in the program";
    }
}