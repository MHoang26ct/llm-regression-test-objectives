package org.research.testdesign.dtt;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InsuranceRiskServiceTest {
    private final InsuranceRiskService service = new InsuranceRiskService();

    @Test
    void testSuspendedLicenseDeclined() {
        var quote = service.assessRisk(30, 150, false, true);
        assertEquals(InsuranceRiskService.RiskCategory.DECLINED, quote.category());
    }

    @Test
    void testYoungDriverHighAndModerate() {
        var high = service.assessRisk(20, 220, false, false);
        assertEquals(InsuranceRiskService.RiskCategory.HIGH, high.category());
        assertEquals(50.0, high.surchargePercent());

        var mod = service.assessRisk(20, 150, false, false);
        assertEquals(InsuranceRiskService.RiskCategory.MODERATE, mod.category());
        assertEquals(20.0, mod.surchargePercent());
    }

    @Test
    void testAdultDriverAccidentAndClean() {
        var mod = service.assessRisk(35, 180, true, false);
        assertEquals(InsuranceRiskService.RiskCategory.MODERATE, mod.category());
        assertEquals(25.0, mod.surchargePercent());

        var std = service.assessRisk(35, 180, false, false);
        assertEquals(InsuranceRiskService.RiskCategory.STANDARD, std.category());
        assertEquals(0.0, std.surchargePercent());
    }

    @Test
    void testInvalidDriverAgeAndHp() {
        assertThrows(IllegalArgumentException.class, () -> service.assessRisk(15, 150, false, false));
        assertThrows(IllegalArgumentException.class, () -> service.assessRisk(30, 0, false, false));
    }
}
