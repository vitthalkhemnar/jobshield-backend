package dev.jobshield.api.dto;

import dev.jobshield.domain.RiskLevel;
import java.util.List;

public record AnalyzeResponse(RiskLevel riskLevel, int score, List<WarningResponse> warnings,
                              List<String> safetyTips) {}
