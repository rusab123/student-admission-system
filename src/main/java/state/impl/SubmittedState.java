package state.impl;

import state.AdmissionContext;
import state.AdmissionState;

public class SubmittedState implements AdmissionState {

    @Override
    public void handle(AdmissionContext context) {
        System.out.println("   📋 Validating application documents...");
        System.out.println("   ✅ Documents verified successfully");
        System.out.println("   🔍 Checking eligibility criteria...");
        System.out.println("   ✅ Eligibility confirmed");
        System.out.println("   ➡️ Transitioning to VERIFIED state");
        context.setState(new VerifiedState());
    }

    @Override
    public void reject(AdmissionContext context) {
        System.out.println("   ❌ Application rejected at submission stage");
        System.out.println("   Reason: Incomplete documents");
        context.setState(new RejectedState());
    }

    @Override
    public String getStateName() {
        return "SUBMITTED";
    }

    @Override
    public String getDescription() {
        return "Application submitted and under initial review";
    }
}