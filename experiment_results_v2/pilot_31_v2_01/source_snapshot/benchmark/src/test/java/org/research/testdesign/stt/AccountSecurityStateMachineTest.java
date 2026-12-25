package org.research.testdesign.stt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AccountSecurityStateMachineTest {
    @Test
    void testThreeFailedLoginsLocksAccount() {
        var sm = new AccountSecurityStateMachine();
        assertEquals(AccountSecurityStateMachine.State.ACTIVE, sm.getCurrentState());
        sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_FAILURE);
        assertEquals(1, sm.getConsecutiveFailedAttempts());
        sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_FAILURE);
        assertEquals(2, sm.getConsecutiveFailedAttempts());
        sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_FAILURE);
        assertEquals(AccountSecurityStateMachine.State.LOCKED_FAILED_LOGINS, sm.getCurrentState());
    }

    @Test
    void testAdminUnlockResetsCounter() {
        var sm = new AccountSecurityStateMachine();
        sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_FAILURE);
        sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_FAILURE);
        sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_FAILURE);
        assertEquals(AccountSecurityStateMachine.State.LOCKED_FAILED_LOGINS, sm.getCurrentState());

        sm.handleEvent(AccountSecurityStateMachine.Event.ADMIN_UNLOCK);
        assertEquals(AccountSecurityStateMachine.State.ACTIVE, sm.getCurrentState());
        assertEquals(0, sm.getConsecutiveFailedAttempts());
    }

    @Test
    void testPasswordResetFlow() {
        var sm = new AccountSecurityStateMachine();
        sm.handleEvent(AccountSecurityStateMachine.Event.REQUIRE_RESET);
        assertEquals(AccountSecurityStateMachine.State.PASSWORD_RESET_REQUIRED, sm.getCurrentState());

        sm.handleEvent(AccountSecurityStateMachine.Event.RESET_SUCCESS);
        assertEquals(AccountSecurityStateMachine.State.ACTIVE, sm.getCurrentState());
    }

    @Test
    void testSuspendedRejectsActions() {
        var sm = new AccountSecurityStateMachine();
        sm.handleEvent(AccountSecurityStateMachine.Event.ADMIN_SUSPEND);
        assertEquals(AccountSecurityStateMachine.State.SUSPENDED, sm.getCurrentState());
        assertThrows(IllegalStateException.class, () -> sm.handleEvent(AccountSecurityStateMachine.Event.LOGIN_SUCCESS));
    }
}
