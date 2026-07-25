package command.impl;

import command.Command;

public class CertificateRequest implements Command {
    private String studentId;
    private String studentName;
    private boolean executed;

    public CertificateRequest(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.executed = false;
    }

    @Override
    public void execute() {
        System.out.println("\n📜 Processing Certificate Request");
        System.out.println("   Student: " + studentName + " (" + studentId + ")");
        System.out.println("   Step 1: Verifying student record");
        System.out.println("   Step 2: Checking certificate eligibility");
        System.out.println("   Step 3: Generating certificate");
        System.out.println("   Step 4: Sending certificate to student");
        System.out.println("✅ Certificate request completed!");
        executed = true;
    }

    @Override
    public void undo() {
        if (executed) {
            System.out.println("↩️ Undoing Certificate Request for: " + studentId);
            System.out.println("   Revoking certificate generation");
            System.out.println("   Notifying student of cancellation");
            executed = false;
        } else {
            System.out.println("⚠️ Nothing to undo for certificate request");
        }
    }

    @Override
    public String getDescription() {
        return "Certificate Request for " + studentName + " (" + studentId + ")";
    }

    @Override
    public String getRequestType() {
        return "CERTIFICATE";
    }
}