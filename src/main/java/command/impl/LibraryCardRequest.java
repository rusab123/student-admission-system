package command.impl;

import command.Command;

public class LibraryCardRequest implements Command {
    private String studentId;
    private String studentName;
    private boolean executed;

    public LibraryCardRequest(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.executed = false;
    }

    @Override
    public void execute() {
        System.out.println("\n📚 Processing Library Card Request");
        System.out.println("   Student: " + studentName + " (" + studentId + ")");
        System.out.println("   Step 1: Verifying student record");
        System.out.println("   Step 2: Checking library eligibility");
        System.out.println("   Step 3: Generating library card");
        System.out.println("   Step 4: Activating library card");
        System.out.println("✅ Library Card request completed!");
        executed = true;
    }

    @Override
    public void undo() {
        if (executed) {
            System.out.println("↩️ Undoing Library Card Request for: " + studentId);
            System.out.println("   Deactivating library card");
            System.out.println("   Notifying student of cancellation");
            executed = false;
        } else {
            System.out.println("⚠️ Nothing to undo for library card request");
        }
    }

    @Override
    public String getDescription() {
        return "Library Card Request for " + studentName + " (" + studentId + ")";
    }

    @Override
    public String getRequestType() {
        return "LIBRARY_CARD";
    }
}