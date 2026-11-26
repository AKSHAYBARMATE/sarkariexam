package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivePlanResponse {

    // 1. Candidate Info
    private Long candidateId;
    private String candidateName;
    private String mobileNumber;

    // 2. Subscription Status Overview (Main flags for Mobile App)
    private Boolean isPremiumActive; // true agar plan active aur valid hai
    private Boolean hasActivePlan; // true agar candidate ke paas active plan hai
    private String planStatus; // "ACTIVE", "EXPIRED", "FREE_TIER"
    private String planType; // "SUBSCRIPTION_PACK", "TEST_SERIES", "FREE"
    private String badgeText; // "PRO", "PREMIUM", "FREE"

    // 3. Current Plan Details
    private Long planId; // packId ya testSeriesId
    private String planName; // e.g. "Sarkari Pariksha All Access Pass"
    private String planCode; // e.g. "ALL_ACCESS_ANNUAL"
    private String planDescription;
    private BigDecimal amountPaid;
    private String licenseKey; // e.g. "LIC-ABC123XYZ"
    private Long purchaseId;
    private String orderNumber;

    // 4. Validity Timeline (kb tk validity hai)
    private Date startDate;
    private Date expiryDate;
    private String startDateFormatted; // e.g. "2026-11-20"
    private String expiryDateFormatted; // e.g. "2027-11-20"
    private Long daysRemaining; // e.g. 358 (0 if expired)
    private Boolean isExpired; // false agar active hai
    private String validityMessage; // "Valid till 20 Nov 2027 (358 days left)"

    // 5. Test Quota & Usage Limits
    private Integer totalMockTests; // e.g. 100 or -1 (unlimited)
    private Integer usedMockTests; // e.g. 24
    private Integer remainingMockTests; // e.g. 76
    private Boolean isUnlimitedTests; // true if unlimited

    // 6. Unlocked Features & Access Scope (Mobile App Unlock Checklist)
    private Boolean allExamsUnlocked; // true if All-Access pack
    private Boolean canAttemptLiveTests; // true
    private Boolean canViewAirAnalysis; // true
    private Boolean canViewSolutions; // true
    private Boolean canDownloadPdf; // true
    private List<String> unlockedFeatures; // ["ALL_MOCK_TESTS", "LIVE_TESTS", "AIR_ANALYSIS", "SOLUTIONS", "PDF_NOTES"]
    private List<Long> unlockedExamIds; // Exam IDs user has access to (empty/null means ALL)
    private List<Long> unlockedTestSeriesIds; // Specific Test Series IDs user purchased
}
