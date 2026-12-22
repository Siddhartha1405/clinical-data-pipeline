
package com.siddhartha.clinical_data_pipeline;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ClinicalServiceTest {

    private final ClinicalService clinicalService =
            new ClinicalService();

    @Test
    void shouldClassifyLabReport() {

        ClinicalRecord record = new ClinicalRecord(
                "TEST-001",
                "Sample blood test and hemoglobin report."
        );

        ClassificationResult result =
                clinicalService.classify(record);

        assertEquals("LAB_REPORT", result.category());
        assertEquals("TEST-001", result.recordId());
        assertEquals("SUCCESS", result.status());
    }

    @Test
    void shouldClassifyRadiologyReport() {

        ClinicalRecord record = new ClinicalRecord(
                "TEST-002",
                "Sample chest X-ray report."
        );

        ClassificationResult result =
                clinicalService.classify(record);

        assertEquals("RADIOLOGY_REPORT", result.category());
        assertEquals("TEST-002", result.recordId());
        assertEquals("SUCCESS", result.status());
    }
}
