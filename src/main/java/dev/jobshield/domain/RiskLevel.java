package dev.jobshield.domain;

public enum RiskLevel {
    LOW, MEDIUM, HIGH;

    public static RiskLevel fromScore(int score) {
        return score >= 60 ? HIGH : score >= 25 ? MEDIUM : LOW;
    }
}
