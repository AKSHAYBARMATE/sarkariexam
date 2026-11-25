package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardHeaderResponse {

    // 1. Candidate Identity
    private Long candidateId;
    private String fullName; // e.g. "Kajaj shrivas"
    private String profilePhoto; // Avatar URL or photo path
    private String highestQualification; // "Graduate"
    private Boolean isVerified; // true
    private String badgeText; // "Graduate • Verified"
    private Boolean isOnline; // true (active indicator green dot)

    // 2. Stat 1: Tests Attempted (Blue Clipboard Icon)
    private Integer testsAttempted; // 24
    private String testsAttemptedLabel; // "Tests Attempted"

    // 3. Stat 2: Average Score (Green Radar/Target Icon)
    private Double averageScore; // 78.0
    private String averageScoreText; // "78%"
    private String averageScoreLabel; // "Average Score"

    // 4. Stat 3: All India Rank (Gold Trophy Icon)
    private Integer allIndiaRank; // 342
    private String allIndiaRankText; // "#342"
    private String allIndiaRankLabel; // "All India Rank"

    // 5. Stat 4: Exam Target (Purple Calendar Icon)
    private Long examTargetDays; // 44
    private String examTargetText; // "44 D"
    private String examTargetLabel; // "Exam Target"
    private String targetExamTitle; // "SSC CGL 2025 Tier-1"
    private String targetExamDate; // "15 Dec 2026"
}
