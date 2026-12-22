
package com.siddhartha.clinical_data_pipeline;

public record ClassificationResult(
    String recordId,
    String category,
    String summary,
    String status
) {
}
