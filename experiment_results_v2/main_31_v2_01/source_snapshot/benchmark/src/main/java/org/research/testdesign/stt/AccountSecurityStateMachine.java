package org.research.testdesign.stt;

public class AccountSecurityStateMachine {
    public enum State { ACTIVE, LOCKED_FAILED_LOGINS, PASSWORD_RESET_REQUIRED, SUSPENDED }
    public enum Event { LOGIN_SUCCESS, LOGIN_FAILURE, REQUIRE_RESET, RESET_SUCCESS, ADMIN_UNLOCK, ADMIN_SUSPEND }

    private State currentState;
    private int consecutiveFailedAttempts;

    public AccountSecurityStateMachine() {
        this.currentState = State.ACTIVE;
        this.consecutiveFailedAttempts = 0;
    }

    public State getCurrentState() {
        return currentState;
    }

    public int getConsecutiveFailedAttempts() {
        return consecutiveFailedAttempts;
    }

    public State handleEvent(Event event) {
        if (event == null) {
            throw new IllegalArgumentException("Event must not be null");
        }
        switch (currentState) {
            case ACTIVE -> {
                if (event == Event.LOGIN_SUCCESS) {
                    consecutiveFailedAttempts = 0;
                } else if (event == Event.LOGIN_FAILURE) {
                    consecutiveFailedAttempts++;
                    if (consecutiveFailedAttempts >= 3) {
                        currentState = State.LOCKED_FAILED_LOGINS;
                    }
                } else if (event == Event.REQUIRE_RESET) {
                    currentState = State.PASSWORD_RESET_REQUIRED;
                } else if (event == Event.ADMIN_SUSPEND) {
                    currentState = State.SUSPENDED;
                } else {
                    throw new IllegalStateException("Event " + event + " not applicable in ACTIVE state");
                }
            }
            case LOCKED_FAILED_LOGINS -> {
                if (event == Event.ADMIN_UNLOCK) {
                    consecutiveFailedAttempts = 0;
                    currentState = State.ACTIVE;
                } else {
                    throw new IllegalStateException("Account is locked; event " + event + " rejected until admin unlock");
                }
            }
            case PASSWORD_RESET_REQUIRED -> {
                if (event == Event.RESET_SUCCESS) {
                    consecutiveFailedAttempts = 0;
                    currentState = State.ACTIVE;
                } else if (event == Event.ADMIN_SUSPEND) {
                    currentState = State.SUSPENDED;
                } else {
                    throw new IllegalStateException("Password reset required; event " + event + " rejected");
                }
            }
            case SUSPENDED -> {
                throw new IllegalStateException("Account suspended; all user authentication events rejected");
            }
        }
        return currentState;
    }
}
