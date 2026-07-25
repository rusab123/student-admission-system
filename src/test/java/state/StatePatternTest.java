package state;

import state.impl.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class StatePatternTest {

    private AdmissionContext context;

    @BeforeEach
    void setUp() {
        context = new AdmissionContext("STU001", "John Doe");
    }

    @Test
    @DisplayName("Verify initial state is Submitted")
    void testInitialState() {
        assertTrue(context.getCurrentState() instanceof SubmittedState);
        assertEquals("SUBMITTED", context.getCurrentState().getStateName());
    }

    @Test
    @DisplayName("Verify transition from Submitted to Verified")
    void testSubmittedToVerified() {
        context.process();
        assertTrue(context.getCurrentState() instanceof VerifiedState);
        assertEquals("VERIFIED", context.getCurrentState().getStateName());
    }

    @Test
    @DisplayName("Verify transition from Verified to Approved")
    void testVerifiedToApproved() {
        context.process(); // Submitted -> Verified
        context.process(); // Verified -> Approved
        assertTrue(context.getCurrentState() instanceof ApprovedState);
        assertEquals("APPROVED", context.getCurrentState().getStateName());
    }

    @Test
    @DisplayName("Verify transition from Approved to Enrolled")
    void testApprovedToEnrolled() {
        context.process(); // Submitted -> Verified
        context.process(); // Verified -> Approved
        context.process(); // Approved -> Enrolled
        assertTrue(context.getCurrentState() instanceof EnrolledState);
        assertEquals("ENROLLED", context.getCurrentState().getStateName());
    }

    @Test
    @DisplayName("Verify rejection works")
    void testRejection() {
        context.reject();
        assertTrue(context.getCurrentState() instanceof RejectedState);
        assertEquals("REJECTED", context.getCurrentState().getStateName());
    }

    @Test
    @DisplayName("Verify cannot process rejected application")
    void testCannotProcessRejected() {
        context.reject();
        context.process();
        assertTrue(context.getCurrentState() instanceof RejectedState);
    }

    @Test
    @DisplayName("Verify state object is not null")
    void testStateNotNull() {
        assertNotNull(context.getCurrentState());
        assertNotNull(new SubmittedState());
        assertNotNull(new VerifiedState());
        assertNotNull(new ApprovedState());
        assertNotNull(new EnrolledState());
        assertNotNull(new RejectedState());
    }
}