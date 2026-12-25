package org.research.testdesign.stt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SubscriptionStateMachineTest {
    @Test
    void testTrialToActive() {
        var sm = new SubscriptionStateMachine();
        assertEquals(SubscriptionStateMachine.State.TRIAL, sm.getCurrentState());
        assertEquals(SubscriptionStateMachine.State.ACTIVE, sm.handleEvent(SubscriptionStateMachine.Event.UPGRADE));
    }

    @Test
    void testActiveToPastDueToActive() {
        var sm = new SubscriptionStateMachine(SubscriptionStateMachine.State.ACTIVE);
        assertEquals(SubscriptionStateMachine.State.PAST_DUE, sm.handleEvent(SubscriptionStateMachine.Event.PAYMENT_FAILS));
        assertEquals(SubscriptionStateMachine.State.ACTIVE, sm.handleEvent(SubscriptionStateMachine.Event.PAYMENT_RECOVERS));
    }

    @Test
    void testPastDueToExpired() {
        var sm = new SubscriptionStateMachine(SubscriptionStateMachine.State.PAST_DUE);
        assertEquals(SubscriptionStateMachine.State.EXPIRED, sm.handleEvent(SubscriptionStateMachine.Event.GRACE_EXCEEDED));
    }

    @Test
    void testCancelAndReactivate() {
        var sm = new SubscriptionStateMachine(SubscriptionStateMachine.State.ACTIVE);
        assertEquals(SubscriptionStateMachine.State.CANCELED, sm.handleEvent(SubscriptionStateMachine.Event.USER_CANCEL));
        assertEquals(SubscriptionStateMachine.State.ACTIVE, sm.handleEvent(SubscriptionStateMachine.Event.REACTIVATE));
    }
}
