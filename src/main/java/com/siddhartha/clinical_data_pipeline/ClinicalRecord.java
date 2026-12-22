
package com.siddhartha.clinical_data_pipeline;

import jakarta.validation.constraints.NotBlank;

public record ClinicalRecord(

    @NotBlank(message = "Record ID is required")
    String recordId,

    @NotBlank(message = "Clinical text is required")
    String clinicalText

) {
}
