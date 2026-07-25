package command;

import command.impl.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class CommandPatternTest {

    private ServiceRequestInvoker invoker;

    @BeforeEach
    void setUp() {
        invoker = new ServiceRequestInvoker();
    }

    @Test
    @DisplayName("Verify Transcript Request executed")
    void testTranscriptRequest() {
        TranscriptRequest command = new TranscriptRequest("STU001", "John Doe");
        assertNotNull(command);
        assertEquals("TRANSCRIPT", command.getRequestType());
        assertDoesNotThrow(() -> command.execute());
    }

    @Test
    @DisplayName("Verify Certificate Request executed")
    void testCertificateRequest() {
        CertificateRequest command = new CertificateRequest("STU002", "Jane Smith");
        assertNotNull(command);
        assertEquals("CERTIFICATE", command.getRequestType());
        assertDoesNotThrow(() -> command.execute());
    }

    @Test
    @DisplayName("Verify ID Card Request executed")
    void testIDCardRequest() {
        IDCardRequest command = new IDCardRequest("STU003", "Bob Johnson");
        assertNotNull(command);
        assertEquals("ID_CARD", command.getRequestType());
        assertDoesNotThrow(() -> command.execute());
    }

    @Test
    @DisplayName("Verify Library Card Request executed")
    void testLibraryCardRequest() {
        LibraryCardRequest command = new LibraryCardRequest("STU004", "Alice Brown");
        assertNotNull(command);
        assertEquals("LIBRARY_CARD", command.getRequestType());
        assertDoesNotThrow(() -> command.execute());
    }

    @Test
    @DisplayName("Verify undo functionality works")
    void testUndoFunctionality() {
        TranscriptRequest command = new TranscriptRequest("STU001", "John Doe");
        command.execute();
        assertDoesNotThrow(() -> command.undo());
    }

    @Test
    @DisplayName("Verify command history tracking works")
    void testCommandHistory() {
        invoker.submitRequest(new TranscriptRequest("STU001", "John Doe"));
        invoker.submitRequest(new CertificateRequest("STU002", "Jane Smith"));

        assertEquals(2, invoker.getHistorySize());
        invoker.undoLastRequest();
        assertEquals(1, invoker.getHistorySize());
    }
}