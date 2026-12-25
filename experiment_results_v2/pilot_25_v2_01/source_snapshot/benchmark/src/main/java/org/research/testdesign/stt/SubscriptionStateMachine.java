package org.research.testdesign.stt;

public class SubscriptionStateMachine {
    public enum State { TRIAL, ACTIVE, PAST_DUE, CANCELED, EXPIRED }
    public enum Event { UPGRADE, PAYMENT_FAILS, PAYMENT_RECOVERS, USER_CANCEL, REACTIVATE, GRACE_EXCEEDED, CYCLE_END }

    private State currentState;

    public SubscriptionStateMachine() {
        this.currentState = State.TRIAL;
    }

    public SubscriptionStateMachine(State initialState) {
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
            case TRIAL -> {
                if (event == Event.UPGRADE) {
                    currentState = State.ACTIVE;
                } else if (event == Event.CYCLE_END) {
                    currentState = State.EXPIRED;
                } else {
                    throw new IllegalStateException("Cannot process " + event + " in TRIAL state");
                }
            }
            case ACTIVE -> {
                if (event == Event.PAYMENT_FAILS) {
                    currentState = State.PAST_DUE;
                } else if (event == Event.USER_CANCEL) {
                    currentState = State.CANCELED;
                } else {
                    throw new IllegalStateException("Cannot process " + event + " in ACTIVE state");
                }
            }
            case PAST_DUE -> {
                if (event == Event.PAYMENT_RECOVERS) {
                    currentState = State.ACTIVE;
                } else if (event == Event.GRACE_EXCEEDED) {
                    currentState = State.EXPIRED;
                } else {
                    throw new IllegalStateException("Cannot process " + event + " in PAST_DUE state");
                }
            }
            case CANCELED -> {
                if (event == Event.REACTIVATE) {
                    currentState = State.ACTIVE;
                } else if (event == Event.CYCLE_END) {
                    currentState = State.EXPIRED;
                } else {
                    throw new IllegalStateException("Cannot process " + event + " in CANCELED state");
                }
            }
            case EXPIRED -> {
                if (event == Event.UPGRADE) {
                    currentState = State.ACTIVE;
                } else {
                    throw new IllegalStateException("Cannot process " + event + " in terminal EXPIRED state");
                }
            }
        }
        return currentState;
    }
}
