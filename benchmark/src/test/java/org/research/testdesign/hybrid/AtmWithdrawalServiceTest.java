package org.research.testdesign.hybrid;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtmWithdrawalServiceTest {
    @Test
    void testWithdrawalHappyPath() {
        var atm = new AtmWithdrawalService(1000.0, 400.0);
        assertEquals(AtmWithdrawalService.CardState.PIN_VERIFIED, atm.enterPin("1234", "1234"));

        var result = atm.requestWithdrawal(100.0);
        assertEquals(AtmWithdrawalService.WithdrawalStatus.SUCCESS, result.status());
        assertEquals(100.0, result.dispensedAmount());
        assertEquals(900.0, result.remainingBalance());
    }

    @Test
    void testPinBlockedAfterThreeAttempts() {
        var atm = new AtmWithdrawalService(1000.0, 400.0);
        atm.enterPin("0000", "1234");
        atm.enterPin("0000", "1234");
        assertEquals(AtmWithdrawalService.CardState.PIN_BLOCKED, atm.enterPin("0000", "1234"));

        var result = atm.requestWithdrawal(50.0);
        assertEquals(AtmWithdrawalService.WithdrawalStatus.CARD_NOT_VERIFIED, result.status());
    }

    @Test
    void testBoundaryWithdrawalAmounts() {
        var atm = new AtmWithdrawalService(1000.0, 1000.0);
        atm.enterPin("1234", "1234");

        // minimum valid
        assertEquals(AtmWithdrawalService.WithdrawalStatus.SUCCESS, atm.requestWithdrawal(20.0).status());
        // below minimum
        assertEquals(AtmWithdrawalService.WithdrawalStatus.INVALID_AMOUNT, atm.requestWithdrawal(10.0).status());
        // above maximum
        assertEquals(AtmWithdrawalService.WithdrawalStatus.INVALID_AMOUNT, atm.requestWithdrawal(600.0).status());
        // non-multiple of 10
        assertEquals(AtmWithdrawalService.WithdrawalStatus.INVALID_AMOUNT, atm.requestWithdrawal(25.0).status());
    }

    @Test
    void testInsufficientFundsAndDailyLimit() {
        var atm = new AtmWithdrawalService(100.0, 500.0);
        atm.enterPin("1234", "1234");
        assertEquals(AtmWithdrawalService.WithdrawalStatus.INSUFFICIENT_FUNDS, atm.requestWithdrawal(200.0).status());

        var atmLimit = new AtmWithdrawalService(1000.0, 50.0);
        atmLimit.enterPin("1234", "1234");
        assertEquals(AtmWithdrawalService.WithdrawalStatus.DAILY_LIMIT_EXCEEDED, atmLimit.requestWithdrawal(100.0).status());
    }
}
