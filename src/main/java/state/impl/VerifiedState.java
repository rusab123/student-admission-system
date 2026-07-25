package state.impl;

import state.AdmissionContext;
import state.AdmissionState;

public class VerifiedState implements AdmissionState {

    @Override
    public void handle(AdmissionContext context) {
        System.out.println("   📊 Reviewing academic records...");
        System.out.println("   ✅ Academic records verified");
        System.out.println("   📈 Evaluating entrance exam results...");
        System.out.println("   ✅ Exam results satisfactory");
        System.out.println("   ➡️ Transitioning to APPROVED state");
        context.setState(new ApprovedState());
    }

    @Override
    public void reject(AdmissionContext context) {
        System.out.println("   ❌ Application rejected at verification stage");
        System.out.println("   Reason: Insufficient academic qualifications");
        context.setState(new RejectedState());
    }

    @Override
    public String getStateName() {
        return "VERIFIED";
    }

    @Override
    public String getDescription() {
        return "Application verified and under review for approval";
    }
}