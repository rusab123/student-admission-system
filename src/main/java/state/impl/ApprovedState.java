package state.impl;

import state.AdmissionContext;
import state.AdmissionState;

public class ApprovedState implements AdmissionState {

    @Override
    public void handle(AdmissionContext context) {
        System.out.println("   📜 Generating admission letter...");
        System.out.println("   💳 Creating student account...");
        System.out.println("   📧 Sending welcome email...");
        System.out.println("   ✅ Admission process complete");
        System.out.println("   ➡️ Transitioning to ENROLLED state");
        context.setState(new EnrolledState());
    }

    @Override
    public void reject(AdmissionContext context) {
        System.out.println("   ❌ Cannot reject application after approval");
        System.out.println("   Application already approved");
    }

    @Override
    public String getStateName() {
        return "APPROVED";
    }

    @Override
    public String getDescription() {
        return "Application approved, awaiting enrollment";
    }
}