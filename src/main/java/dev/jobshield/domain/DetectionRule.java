package dev.jobshield.domain;

import java.util.regex.Pattern;

public record DetectionRule(String id, int weight, Pattern pattern, String reason, String tip) {
    public boolean matches(String normalizedText) {
        return pattern.matcher(normalizedText).find();
    }
}
