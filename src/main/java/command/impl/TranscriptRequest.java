package command.impl;

import command.Command;

public class TranscriptRequest implements Command {
    private String studentId;
    private String studentName;
    private boolean executed;

    public TranscriptRequest(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.executed = false;
    }

    @Override
    public void execute() {
        System.out.println("\n📄 Processing Transcript Request");
        System.out.println("   Student: " + studentName + " (" + studentId + ")");
        System.out.println("   Step 1: Verifying student record");
        System.out.println("   Step 2: Checking transcript eligibility");
        System.out.println("   Step 3: Generating transcript");
        System.out.println("   Step 4: Sending transcript to student");
        System.out.println("✅ Transcript request completed!");
        executed = true;
    }

    @Override
    public void undo() {
        if (executed) {
            System.out.println("↩️ Undoing Transcript Request for: " + studentId);
            System.out.println("   Revoking transcript generation");
            System.out.println("   Notifying student of cancellation");
            executed = false;
        } else {
            System.out.println("⚠️ Nothing to undo for transcript request");
        }
    }

    @Override
    public String getDescription() {
        return "Transcript Request for " + studentName + " (" + studentId + ")";
    }

    @Override
    public String getRequestType() {
        return "TRANSCRIPT";
    }
}