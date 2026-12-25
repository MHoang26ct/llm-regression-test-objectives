package org.research.testdesign.hybrid;

public class AtmWithdrawalService {
    public enum CardState { INSERTED, PIN_VERIFIED, PIN_BLOCKED, EJECTED }
    public enum WithdrawalStatus { SUCCESS, INSUFFICIENT_FUNDS, DAILY_LIMIT_EXCEEDED, INVALID_AMOUNT, CARD_NOT_VERIFIED }

    public record WithdrawalResult(WithdrawalStatus status, double dispensedAmount, double remainingBalance, CardState cardState) {}

    private CardState cardState = CardState.INSERTED;
    private int pinAttempts = 0;
    private double balance;
    private double dailyLimitRemaining;

    public static final double MIN_WITHDRAWAL = 20.0;
    public static final double MAX_SINGLE_WITHDRAWAL = 500.0;
    public static final double WITHDRAWAL_MULTIPLE = 10.0;

    public AtmWithdrawalService(double initialBalance, double dailyLimit) {
        this.balance = initialBalance;
        this.dailyLimitRemaining = dailyLimit;
    }

    public CardState enterPin(String enteredPin, String correctPin) {
        if (cardState != CardState.INSERTED) {
            throw new IllegalStateException("Card must be in INSERTED state to enter PIN");
        }
        if (correctPin.equals(enteredPin)) {
            cardState = CardState.PIN_VERIFIED;
            pinAttempts = 0;
        } else {
            pinAttempts++;
            if (pinAttempts >= 3) {
                cardState = CardState.PIN_BLOCKED;
            }
        }
        return cardState;
    }

    public WithdrawalResult requestWithdrawal(double amount) {
        if (cardState != CardState.PIN_VERIFIED) {
            return new WithdrawalResult(WithdrawalStatus.CARD_NOT_VERIFIED, 0.0, balance, cardState);
        }
        if (amount < MIN_WITHDRAWAL || amount > MAX_SINGLE_WITHDRAWAL || (amount % WITHDRAWAL_MULTIPLE != 0.0)) {
            return new WithdrawalResult(WithdrawalStatus.INVALID_AMOUNT, 0.0, balance, cardState);
        }
        if (amount > balance) {
            return new WithdrawalResult(WithdrawalStatus.INSUFFICIENT_FUNDS, 0.0, balance, cardState);
        }
        if (amount > dailyLimitRemaining) {
            return new WithdrawalResult(WithdrawalStatus.DAILY_LIMIT_EXCEEDED, 0.0, balance, cardState);
        }

        balance -= amount;
        dailyLimitRemaining -= amount;
        return new WithdrawalResult(WithdrawalStatus.SUCCESS, amount, balance, cardState);
    }

    public CardState ejectCard() {
        cardState = CardState.EJECTED;
        return cardState;
    }

    public CardState getCardState() { return cardState; }
    public int getPinAttempts() { return pinAttempts; }
    public double getBalance() { return balance; }
}
