package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardEntryResponse {

    private Integer rank;
    private Long candidateId;
    private String candidateName;
    private String state;
    private String profilePhoto;
    private Double score;
    private Double accuracy;
    private Boolean isCurrentUser;
    private Double topPercentage;
    private Integer totalTimeTakenSeconds;
}
