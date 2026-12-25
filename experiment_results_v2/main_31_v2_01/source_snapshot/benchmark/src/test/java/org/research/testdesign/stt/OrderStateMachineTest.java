package org.research.testdesign.stt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderStateMachineTest {
    @Test
    void testHappyPathFulfill() {
        var sm = new OrderStateMachine();
        assertEquals(OrderStateMachine.State.CREATED, sm.getCurrentState());
        assertEquals(OrderStateMachine.State.PAID, sm.handleEvent(OrderStateMachine.Event.PAY));
        assertEquals(OrderStateMachine.State.FULFILLED, sm.handleEvent(OrderStateMachine.Event.FULFILL));
    }

    @Test
    void testCancelFromCreated() {
        var sm = new OrderStateMachine();
        assertEquals(OrderStateMachine.State.CANCELLED, sm.handleEvent(OrderStateMachine.Event.CANCEL));
    }

    @Test
    void testCancelFromPaidRefunds() {
        var sm = new OrderStateMachine(OrderStateMachine.State.PAID);
        assertEquals(OrderStateMachine.State.REFUNDED, sm.handleEvent(OrderStateMachine.Event.CANCEL));
    }

    @Test
    void testInvalidTransitionsThrow() {
        var sm = new OrderStateMachine();
        assertThrows(IllegalStateException.class, () -> sm.handleEvent(OrderStateMachine.Event.FULFILL));
    }
}
