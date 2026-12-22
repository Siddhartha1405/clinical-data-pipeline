
package com.siddhartha.clinical_data_pipeline;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.JsonNode;

import java.util.Set;

@RestController
@RequestMapping("/api/clinical")
public class ClinicalController {

    private final ClinicalService clinicalService;
    private final ClaudeService claudeService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final Set<String> CATEGORIES = Set.of(
            "LAB_REPORT",
            "RADIOLOGY_REPORT",
            "PRESCRIPTION",
            "DISCHARGE_SUMMARY",
            "GENERAL_CLINICAL_NOTE"
    );

    public ClinicalController(
            ClinicalService clinicalService,
            ClaudeService claudeService) {

        this.clinicalService = clinicalService;
        this.claudeService = claudeService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the Clinical Data Pipeline API";
    }

    @PostMapping("/classify")
    public ClassificationResult classify(
            @Valid @RequestBody ClinicalRecord record) {

        return clinicalService.classify(record);
    }

    @PostMapping("/classify-ai")
    public ClassificationResult classifyAI(
            @Valid @RequestBody ClinicalRecord record) {

        try {

            String response = claudeService.classifyWithAI(
                    record.clinicalText()
            );

            JsonNode root = objectMapper.readTree(response);

            String aiText = root.path("content")
                    .path(0)
                    .path("text")
                    .asText();

            aiText = aiText.replace("```json", "")
                    .replace("```", "")
                    .trim();

            JsonNode result = objectMapper.readTree(aiText);

            String category = result.path("category").asText();
            String summary = result.path("summary").asText();

            if (!CATEGORIES.contains(category)
                    || summary.isBlank()) {

                throw new IllegalArgumentException(
                        "Invalid AI classification response"
                );
            }

            return new ClassificationResult(
                    record.recordId(),
                    category,
                    summary,
                    "SUCCESS"
            );

        } catch (Exception e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "AI classification failed"
            );
        }
    }
}
