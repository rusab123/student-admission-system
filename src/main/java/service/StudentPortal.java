package service;

import command.ServiceRequestInvoker;
import command.impl.*;

public class StudentPortal {
    private ServiceRequestInvoker invoker;

    public StudentPortal() {
        this.invoker = new ServiceRequestInvoker();
    }

    public void requestTranscript(String studentId, String studentName) {
        invoker.submitRequest(new TranscriptRequest(studentId, studentName));
    }

    public void requestCertificate(String studentId, String studentName) {
        invoker.submitRequest(new CertificateRequest(studentId, studentName));
    }

    public void requestIDCard(String studentId, String studentName) {
        invoker.submitRequest(new IDCardRequest(studentId, studentName));
    }

    public void requestLibraryCard(String studentId, String studentName) {
        invoker.submitRequest(new LibraryCardRequest(studentId, studentName));
    }

    public void undoLastRequest() {
        invoker.undoLastRequest();
    }

    public void showRequestHistory() {
        invoker.showHistory();
    }
}