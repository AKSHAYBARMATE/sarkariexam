package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiveAirAnalysisResponse {

    private Long mockTestId;
    private String mockTestName;
    private Long examId;
    private String examName;
    private String examCode;
    private LocalDate resultDeclareDate;

    // 1. Candidate's AIR & Performance Summary
    private Integer yourAir; // e.g. 342
    private Integer totalAspirants; // e.g. 48650
    private Double percentile; // e.g. 99.3
    private Double topPercentage; // e.g. 0.7
    private Double score; // e.g. 154.5
    private Double totalMarks; // e.g. 200.0
    private String selectionStatus; // "Safe Zone (Tier-1 Qualified)"
    private Double netAccuracy; // 84.2%
    private Integer avgTimePerQuestionSeconds; // 48s

    // 2. Cutoff Prediction Card
    private Double expectedCutoff; // 142.5 Marks
    private Double cutoffDifference; // +12.0
    private String cutoffStatusMessage; // "Your score is +12.0 marks above the expected qualifying cutoff."

    // 3. All India Top Aspirants (Podium Top 3)
    private List<LeaderboardEntryResponse> topAspirants;

    // 4. Subject Scores vs Topper
    private List<SubjectAnalysisResponse> subjectScores;

    // 5. Candidate's own row in leaderboard
    private LeaderboardEntryResponse yourEntry;

    // 6. Complete Leaderboard (Initial slice)
    private List<LeaderboardEntryResponse> leaderboard;
}
