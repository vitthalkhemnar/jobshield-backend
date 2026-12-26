package dev.jobshield.service;

import dev.jobshield.api.dto.AnalyzeResponse;
import dev.jobshield.api.dto.WarningResponse;
import dev.jobshield.domain.RiskLevel;
import dev.jobshield.rules.RecruitmentRuleCatalog;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnalysisService {
    private final TextNormalizer normalizer;
    private final RecruitmentRuleCatalog catalog;

    public AnalysisService(TextNormalizer normalizer, RecruitmentRuleCatalog catalog) {
        this.normalizer = normalizer;
        this.catalog = catalog;
    }

    public AnalyzeResponse analyze(String input) {
        String text = normalizer.normalize(input);
        var warnings = new ArrayList<WarningResponse>();
        var tips = new ArrayList<String>();
        int score = 0;
        for (var rule : catalog.rules()) {
            if (rule.matches(text)) {
                score += rule.weight();
                warnings.add(new WarningResponse(rule.id(), rule.reason()));
                tips.add(rule.tip());
            }
        }
        score = Math.min(100, score);
        tips.add("Confirm the recruiter and opening through an independently obtained company contact.");
        return new AnalyzeResponse(RiskLevel.fromScore(score), score, List.copyOf(warnings), List.copyOf(tips));
    }
}
