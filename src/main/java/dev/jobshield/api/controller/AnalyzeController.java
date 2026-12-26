package dev.jobshield.api.controller;

import dev.jobshield.api.dto.AnalyzeRequest;
import dev.jobshield.api.dto.AnalyzeResponse;
import dev.jobshield.service.AnalysisService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AnalyzeController {
    private final AnalysisService service;
    public AnalyzeController(AnalysisService service) { this.service = service; }

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(@Valid @RequestBody AnalyzeRequest request) {
        return service.analyze(request.text());
    }
}
