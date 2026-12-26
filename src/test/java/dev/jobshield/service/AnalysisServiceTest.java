package dev.jobshield.service;

import dev.jobshield.api.dto.WarningResponse;
import dev.jobshield.domain.RiskLevel;
import dev.jobshield.rules.RecruitmentRuleCatalog;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class AnalysisServiceTest {
    private final AnalysisService service = new AnalysisService(new TextNormalizer(), new RecruitmentRuleCatalog());

    @Test void ordinaryInvitationIsLowRisk() {
        assertThat(service.analyze("We would like to schedule an interview next week.").riskLevel()).isEqualTo(RiskLevel.LOW);
    }
    @Test void combinesEachSignalOnceAndCapsScore() {
        var result = service.analyze("Pay a registration fee today. Send bank details immediately https://bit.ly/job");
        assertThat(result.score()).isEqualTo(100);
        assertThat(result.warnings()).extracting(WarningResponse::id)
            .containsExactly("UPFRONT_FEE", "BANK_DETAILS", "URGENCY", "SUSPICIOUS_LINK");
        assertThat(service.analyze("URGENT urgent urgent").score()).isEqualTo(25);
    }
    @Test void normalizesAndRetainsBenignMentionsAsSignals() {
        assertThat(service.analyze("  REGISTRATION   FEE ").riskLevel()).isEqualTo(RiskLevel.HIGH);
        assertThat(service.analyze("We never ask for a registration fee.").warnings())
            .extracting(WarningResponse::id).contains("UPFRONT_FEE");
    }
}
