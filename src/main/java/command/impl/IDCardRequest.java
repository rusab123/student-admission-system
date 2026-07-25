package command.impl;

import command.Command;

public class IDCardRequest implements Command {
    private String studentId;
    private String studentName;
    private boolean executed;

    public IDCardRequest(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.executed = false;
    }

    @Override
    public void execute() {
        System.out.println("\n🪪 Processing ID Card Request");
        System.out.println("   Student: " + studentName + " (" + studentId + ")");
        System.out.println("   Step 1: Verifying student record");
        System.out.println("   Step 2: Taking photo");
        System.out.println("   Step 3: Generating ID card");
        System.out.println("   Step 4: Printing ID card");
        System.out.println("✅ ID Card request completed!");
        executed = true;
    }

    @Override
    public void undo() {
        if (executed) {
            System.out.println("↩️ Undoing ID Card Request for: " + studentId);
            System.out.println("   Destroying ID card");
            System.out.println("   Notifying student of cancellation");
            executed = false;
        } else {
            System.out.println("⚠️ Nothing to undo for ID card request");
        }
    }

    @Override
    public String getDescription() {
        return "ID Card Request for " + studentName + " (" + studentId + ")";
    }

    @Override
    public String getRequestType() {
        return "ID_CARD";
    }
}