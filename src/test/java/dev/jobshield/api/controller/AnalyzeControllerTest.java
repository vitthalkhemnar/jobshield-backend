package dev.jobshield.api.controller;

import dev.jobshield.api.exception.ApiExceptionHandler;
import dev.jobshield.config.WebConfig;
import dev.jobshield.filter.RequestSizeFilter;
import dev.jobshield.rules.RecruitmentRuleCatalog;
import dev.jobshield.service.AnalysisService;
import dev.jobshield.service.TextNormalizer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnalyzeController.class)
@Import({AnalysisService.class, TextNormalizer.class, RecruitmentRuleCatalog.class,
    WebConfig.class, RequestSizeFilter.class, ApiExceptionHandler.class})
class AnalyzeControllerTest {
    @Autowired MockMvc mvc;

    @Test void validatesRequests() throws Exception {
        for (String body : new String[]{"{}", "{\"text\":null}", "{\"text\":\"  \"}", "{\"text\":\"" + "x".repeat(5001) + "\"}", "{"}) {
            mvc.perform(post("/api/analyze").contentType("application/json").content(body))
                .andExpect(status().isBadRequest());
        }
    }
    @Test void returnsAnalysisContract() throws Exception {
        mvc.perform(post("/api/analyze").contentType("application/json").content("{\"text\":\"Pay a registration fee today\"}"))
            .andExpect(status().isOk()).andExpect(jsonPath("$.riskLevel").value("HIGH"))
            .andExpect(jsonPath("$.score").value(85))
            .andExpect(jsonPath("$.warnings[0].id").value("UPFRONT_FEE"))
            .andExpect(jsonPath("$.safetyTips").isArray());
    }
    @Test void rejectsOversizeBody() throws Exception {
        mvc.perform(post("/api/analyze").contentType("application/json").content("x".repeat(32769)))
            .andExpect(status().isPayloadTooLarge());
    }
}
