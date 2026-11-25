package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubjectAnalysisResponse {

    private Long subjectId;
    private String subjectName; // Quantitative Aptitude, Reasoning Ability, English Comprehension, General Awareness
    private Double yourScore; // 45.0
    private Double topperScore; // 50.0
    private Double batchAvg; // 28.5
    private Double accuracy; // 90.0%
    private Double maxMarks; // 50.0
    private String status; // "Strong", "Average", "Needs Focus"
}
