package org.research.testdesign.dtt;

public class CreditApprovalService {
    public enum Decision {
        APPROVED_TIER_1,
        APPROVED_TIER_2,
        MANUAL_REVIEW,
        REJECTED
    }

    public record DecisionResult(Decision decision, double interestRate, String reason) {}

    public DecisionResult evaluate(int creditScore, double debtToIncomeRatio, int employmentYears) {
        if (creditScore < 300 || creditScore > 850) {
            throw new IllegalArgumentException("Credit score must be between 300 and 850");
        }
        if (debtToIncomeRatio < 0.0 || debtToIncomeRatio > 1.0) {
            throw new IllegalArgumentException("Debt-to-income ratio must be between 0.0 and 1.0");
        }
        if (employmentYears < 0) {
            throw new IllegalArgumentException("Employment years cannot be negative");
        }

        if (creditScore < 650 || debtToIncomeRatio > 0.45) {
            return new DecisionResult(Decision.REJECTED, 0.0, "Credit score below 650 or DTI exceeds 45%");
        }
        if (creditScore >= 720 && debtToIncomeRatio <= 0.35) {
            return new DecisionResult(Decision.APPROVED_TIER_1, 4.5, "Prime tier: credit score >= 720 and DTI <= 35%");
        }
        if (creditScore >= 650 && debtToIncomeRatio <= 0.35 && employmentYears >= 2) {
            return new DecisionResult(Decision.APPROVED_TIER_2, 6.5, "Standard tier: credit 650-719, DTI <= 35%, employment >= 2 years");
        }
        if (creditScore >= 650 && debtToIncomeRatio <= 0.45 && employmentYears >= 3) {
            return new DecisionResult(Decision.MANUAL_REVIEW, 0.0, "Borderline DTI requiring human underwriter review");
        }

        return new DecisionResult(Decision.REJECTED, 0.0, "Insufficient employment stability for risk band");
    }
}
