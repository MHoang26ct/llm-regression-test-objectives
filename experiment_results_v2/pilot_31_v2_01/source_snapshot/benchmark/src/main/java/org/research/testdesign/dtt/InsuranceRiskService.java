package org.research.testdesign.dtt;

public class InsuranceRiskService {
    public enum RiskCategory { STANDARD, MODERATE, HIGH, DECLINED }

    public record PolicyQuote(RiskCategory category, double surchargePercent, String rationale) {}

    public PolicyQuote assessRisk(int driverAge, int horsepower, boolean hasAtFaultAccidents, boolean licenseSuspended) {
        if (driverAge < 16 || driverAge > 100) {
            throw new IllegalArgumentException("Driver age must be between 16 and 100");
        }
        if (horsepower <= 0) {
            throw new IllegalArgumentException("Horsepower must be positive");
        }
        if (licenseSuspended) {
            return new PolicyQuote(RiskCategory.DECLINED, 0.0, "Coverage declined: active license suspension");
        }
        if (driverAge < 25) {
            if (horsepower >= 200) {
                return new PolicyQuote(RiskCategory.HIGH, 50.0, "Young driver with sports vehicle (hp >= 200)");
            } else {
                return new PolicyQuote(RiskCategory.MODERATE, 20.0, "Young driver with standard vehicle (hp < 200)");
            }
        } else {
            if (hasAtFaultAccidents) {
                return new PolicyQuote(RiskCategory.MODERATE, 25.0, "Adult driver with prior at-fault accident history");
            } else {
                return new PolicyQuote(RiskCategory.STANDARD, 0.0, "Clean record adult driver: standard rate");
            }
        }
    }
}
