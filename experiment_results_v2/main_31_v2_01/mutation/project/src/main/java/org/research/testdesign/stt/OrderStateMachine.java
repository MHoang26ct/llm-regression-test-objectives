package org.research.testdesign.stt;

public class OrderStateMachine {
    public enum State { CREATED, PAID, FULFILLED, CANCELLED, REFUNDED }
    public enum Event { PAY, CANCEL, FULFILL }

    private State currentState;

    public OrderStateMachine() {
        this.currentState = State.CREATED;
    }

    public OrderStateMachine(State initialState) {
        if (initialState == null) {
            throw new IllegalArgumentException("Initial state must not be null");
        }
        this.currentState = initialState;
    }

    public State getCurrentState() {
        return currentState;
    }

    public State handleEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event must not be null");
        }
        switch (currentState) {
            case CREATED -> {
                if (event == Event.PAY) {
                    currentState = State.PAID;
                } else if (event == Event.CANCEL) {
                    currentState = State.CANCELLED;
                } else {
                    throw new IllegalStateException("Cannot " + event + " order in CREATED state");
                }
            }
            case PAID -> {
                if (event == Event.FULFILL) {
                    currentState = State.FULFILLED;
                } else if (event == Event.CANCEL) {
                    currentState = State.REFUNDED;
                } else {
                    throw new IllegalStateException("Cannot " + event + " order in PAID state");
                }
            }
            case FULFILLED, CANCELLED, REFUNDED -> {
                throw new IllegalStateException("Cannot " + event + " order in terminal state " + currentState);
            }
        }
        return currentState;
    }
}
