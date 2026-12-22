
package com.siddhartha.clinical_data_pipeline;

import org.springframework.stereotype.Service;
import java.util.Locale;

@Service
public class ClinicalService {

    public ClassificationResult classify(ClinicalRecord record) {

        String text = record.clinicalText()
                .toLowerCase(Locale.ROOT);

        String category;
        String summary;

        if (text.contains("blood test")
                || text.contains("laboratory")
                || text.contains("hemoglobin")) {

            category = "LAB_REPORT";
            summary = "Laboratory-related clinical document.";

        } else if (text.contains("x-ray")
                || text.contains("mri")
                || text.contains("ct scan")) {

            category = "RADIOLOGY_REPORT";
            summary = "Medical imaging document.";

        } else if (text.contains("prescription")
                || text.contains("medication")) {

            category = "PRESCRIPTION";
            summary = "Medication-related document.";

        } else if (text.contains("discharge")) {

            category = "DISCHARGE_SUMMARY";
            summary = "Hospital discharge document.";

        } else {

            category = "GENERAL_CLINICAL_NOTE";
            summary = "General clinical document.";
        }

        return new ClassificationResult(
                record.recordId(),
                category,
                summary,
                "SUCCESS"
        );
    }
}
