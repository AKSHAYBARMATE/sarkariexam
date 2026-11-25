package com.helixion.sarkariPariksha.Services;

import com.helixion.sarkariPariksha.Request.MockTestRequest;
import com.helixion.sarkariPariksha.Request.MockTestSubmissionRequest;
import com.helixion.sarkariPariksha.Response.LiveAirAnalysisResponse;
import com.helixion.sarkariPariksha.Response.LiveLeaderboardResponse;
import com.helixion.sarkariPariksha.Response.MockTestResponse;
import com.helixion.sarkariPariksha.Response.MockTestSubmissionResponse;
import com.helixion.sarkariPariksha.Utils.BaseResponse;

import java.util.List;

public interface MockTestServices {
    BaseResponse<MockTestResponse> saveMockTest(MockTestRequest mockTestRequest);
    BaseResponse<MockTestResponse> saveMockTests(List<MockTestRequest> mockTestRequests);
    BaseResponse<MockTestResponse> getMockTestById(Long id);
    BaseResponse<MockTestResponse> getAllMockTests();
    BaseResponse<MockTestResponse> getMockTestsByExamId(Long examId);
    BaseResponse<MockTestResponse> getMockTestsByTestSeriesId(Long testSeriesId);
    BaseResponse<MockTestResponse> getMockTestsByType(String testType);
    BaseResponse<String> deleteMockTestById(Long id);

    // Get all live mock tests scheduled with window & result declaration time
    BaseResponse<MockTestResponse> getAllLiveMockTests();

    // Mock test paper response save (batch submission via LoginUser context)
    BaseResponse<MockTestSubmissionResponse> submitMockTest(MockTestSubmissionRequest request);

    // Get attempt result by attempt ID
    BaseResponse<MockTestSubmissionResponse> getAttemptResult(Long attemptId);

    // All India Rank & Performance Analysis for candidates who attempted live mock test
    BaseResponse<LiveAirAnalysisResponse> getLiveAirAnalysis(Long mockTestId);

    // Complete live mock test leaderboard with filters (ALL_INDIA, STATE, BATCH)
    BaseResponse<LiveLeaderboardResponse> getLiveLeaderboard(Long mockTestId, String filterType, String state);
}
