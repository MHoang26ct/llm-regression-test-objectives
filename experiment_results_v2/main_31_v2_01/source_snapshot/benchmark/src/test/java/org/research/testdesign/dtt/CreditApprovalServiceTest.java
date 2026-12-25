package org.research.testdesign.dtt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CreditApprovalServiceTest {
    private final CreditApprovalService service = new CreditApprovalService();

    @Test
    void testTier1Approval() {
        var res = service.evaluate(750, 0.30, 5);
        assertEquals(CreditApprovalService.Decision.APPROVED_TIER_1, res.decision());
        assertEquals(4.5, res.interestRate());
    }

    @Test
    void testTier2Approval() {
        var res = service.evaluate(680, 0.32, 2);
        assertEquals(CreditApprovalService.Decision.APPROVED_TIER_2, res.decision());
        assertEquals(6.5, res.interestRate());
    }

    @Test
    void testManualReview() {
        var res = service.evaluate(690, 0.40, 4);
        assertEquals(CreditApprovalService.Decision.MANUAL_REVIEW, res.decision());
    }

    @Test
    void testRejectionDueToLowCreditOrHighDti() {
        var res1 = service.evaluate(600, 0.20, 5);
        assertEquals(CreditApprovalService.Decision.REJECTED, res1.decision());

        var res2 = service.evaluate(800, 0.50, 5);
        assertEquals(CreditApprovalService.Decision.REJECTED, res2.decision());
    }

    @Test
    void testInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> service.evaluate(200, 0.3, 1));
        assertThrows(IllegalArgumentException.class, () -> service.evaluate(700, -0.1, 1));
        assertThrows(IllegalArgumentException.class, () -> service.evaluate(700, 0.3, -1));
    }
}
