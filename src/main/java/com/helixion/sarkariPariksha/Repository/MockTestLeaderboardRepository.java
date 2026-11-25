package com.helixion.sarkariPariksha.Repository;

import com.helixion.sarkariPariksha.Entity.MockTestLeaderboard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MockTestLeaderboardRepository extends JpaRepository<MockTestLeaderboard, Long> {

    List<MockTestLeaderboard> findByMockTest_IdOrderByTestRankAsc(Long mockTestId);

    Optional<MockTestLeaderboard> findByMockTest_IdAndCandidate_Id(Long mockTestId, Long candidateId);

    List<MockTestLeaderboard> findByMockTest_IdAndCandidate_StateOrderByTestRankAsc(Long mockTestId, String state);

    Long countByMockTest_Id(Long mockTestId);
}
