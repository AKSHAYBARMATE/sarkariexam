package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiveLeaderboardResponse {

    private Long mockTestId;
    private String mockTestName;
    private String filterType; // ALL_INDIA, STATE, BATCH
    private String stateName;
    private Integer totalParticipants;
    private LeaderboardEntryResponse yourEntry;
    private List<LeaderboardEntryResponse> leaderboard;
}
