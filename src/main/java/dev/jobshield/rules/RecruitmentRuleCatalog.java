package dev.jobshield.rules;

import dev.jobshield.domain.DetectionRule;
import java.util.List;
import java.util.regex.Pattern;
import org.springframework.stereotype.Component;

@Component
public class RecruitmentRuleCatalog {
    private static DetectionRule rule(String id, int weight, String regex, String reason, String tip) {
        return new DetectionRule(id, weight, Pattern.compile(regex), reason, tip);
    }

    private static final List<DetectionRule> RULES = List.of(
        rule("UPFRONT_FEE", 60, "\\b(?:registration|application|processing|training|joining|placement|security|recruitment|equipment)\\s+(?:fee|fees|deposit|charge)\\b|\\b(?:pay|payment|send)\\b.{0,35}\\b(?:fee|fees|deposit)\\b",
            "Requests an upfront fee or deposit.", "Verify the role through the company’s official careers site before paying."),
        rule("BANK_DETAILS", 40, "\\b(?:bank(?:ing)? (?:details|information|account(?: number)?)|account number|routing number|credit card|debit card|one.time password|otp|social security number)\\b",
            "Mentions sensitive financial or identity information.", "Avoid sharing financial details or codes with an unverified recruiter."),
        rule("URGENCY", 25, "\\b(?:act now|immediately|urgent(?:ly)?|within (?:an? |[0-9]+ )?(?:hour|hours)|today|right now|limited time)\\b",
            "Uses time-sensitive language that may create pressure.", "Take time to verify the offer independently."),
        rule("SUSPICIOUS_LINK", 30, "https?://[^\\s/]*(?:bit\\.ly|tinyurl\\.com|t\\.co|is\\.gd|shorturl\\.at)(?:/|\\b)|https?://[^\\s]+@[^\\s]+",
            "Includes a shortened or potentially misleading link.", "Navigate to the employer’s official website directly instead of opening the link.")
    );

    public List<DetectionRule> rules() { return RULES; }
}
