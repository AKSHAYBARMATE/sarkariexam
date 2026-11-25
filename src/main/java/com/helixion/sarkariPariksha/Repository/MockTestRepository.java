package com.helixion.sarkariPariksha.Repository;

import com.helixion.sarkariPariksha.Entity.MockTestMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MockTestRepository extends JpaRepository<MockTestMaster, Long> {

    List<MockTestMaster> findByExam_Id(Long examId);

    List<MockTestMaster> findByActiveTrue();

    // 1. Regular Non-Live Mock Tests (Standard Practice Tests)
    @Query("SELECT m FROM MockTestMaster m WHERE m.active = true AND (m.isLive = false OR m.isLive IS NULL)")
    List<MockTestMaster> findNonLiveActiveTests();

    @Query("SELECT m FROM MockTestMaster m WHERE m.exam.id = :examId AND m.active = true AND (m.isLive = false OR m.isLive IS NULL)")
    List<MockTestMaster> findNonLiveActiveByExamId(@Param("examId") Long examId);

    @Query("SELECT m FROM MockTestMaster m WHERE m.testSeries.id = :testSeriesId AND m.active = true AND (m.isLive = false OR m.isLive IS NULL)")
    List<MockTestMaster> findNonLiveActiveByTestSeriesId(@Param("testSeriesId") Long testSeriesId);

    @Query("SELECT m FROM MockTestMaster m WHERE m.testType = :testType AND m.active = true AND (m.isLive = false OR m.isLive IS NULL)")
    List<MockTestMaster> findNonLiveActiveByTestType(@Param("testType") String testType);

    // 2. LIVE Mock Tests Only (All India Live Mock Tests)
    @Query("SELECT m FROM MockTestMaster m WHERE m.active = true AND m.isLive = true ORDER BY m.liveStartDate ASC")
    List<MockTestMaster> findActiveLiveTests();

    // Backward-compatible query methods
    List<MockTestMaster> findByExam_IdAndActiveTrue(Long examId);
    List<MockTestMaster> findByTestTypeAndActiveTrue(String testType);
    Long countByExam_IdAndActiveTrue(Long examId);

    // Test Series Mapping
    List<MockTestMaster> findByTestSeries_Id(Long testSeriesId);
    List<MockTestMaster> findByTestSeries_IdAndActiveTrue(Long testSeriesId);
    Long countByTestSeries_IdAndActiveTrue(Long testSeriesId);
    Long countByTestSeries_IdAndFreeTrueAndActiveTrue(Long testSeriesId);
}
