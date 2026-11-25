package com.helixion.sarkariPariksha.Controller;

import com.helixion.sarkariPariksha.Request.MockTestRequest;
import com.helixion.sarkariPariksha.Request.MockTestSubmissionRequest;
import com.helixion.sarkariPariksha.Response.LiveAirAnalysisResponse;
import com.helixion.sarkariPariksha.Response.LiveLeaderboardResponse;
import com.helixion.sarkariPariksha.Response.MockTestResponse;
import com.helixion.sarkariPariksha.Response.MockTestSubmissionResponse;
import com.helixion.sarkariPariksha.Services.MockTestServices;
import com.helixion.sarkariPariksha.Utils.BaseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("MockTest")
@Tag(name = "MockTest Controller", description = "APIs for Mock Test Management")
public class MockTestController {

    @Autowired
    private MockTestServices mockTestServices;

    @PostMapping("/saveMockTest")
    @Operation(summary = "Save or Update Mock Tests (List)", description = "Creates or updates a list of mock tests for exams.")
    public BaseResponse<MockTestResponse> saveMockTest(@RequestBody List<MockTestRequest> mockTestRequests) {
        return mockTestServices.saveMockTests(mockTestRequests);
    }

    @GetMapping("/getMockTestById/{id}")
    @Operation(summary = "Get Mock Test By ID", description = "Fetches mock test details by ID.")
    public BaseResponse<MockTestResponse> getMockTestById(@PathVariable Long id) {
        return mockTestServices.getMockTestById(id);
    }

    @GetMapping("/getAllMockTests")
    @Operation(summary = "Get All Active Practice Mock Tests", description = "Fetches all active regular practice mock tests (live mock tests excluded).")
    public BaseResponse<MockTestResponse> getAllMockTests() {
        return mockTestServices.getAllMockTests();
    }

    @GetMapping({"/getAllLiveMockTests", "/getLiveMockTests"})
    @Operation(summary = "Get All Live Mock Tests", description = "Fetches all scheduled All-India live mock tests with their live window (start/end time) and result declaration time.")
    public BaseResponse<MockTestResponse> getAllLiveMockTests() {
        return mockTestServices.getAllLiveMockTests();
    }

    @GetMapping("/getMockTestsByExam/{examId}")
    @Operation(summary = "Get Mock Tests By Exam ID", description = "Fetches all active mock tests belonging to a specific exam (e.g. all SSC CGL mock tests).")
    public BaseResponse<MockTestResponse> getMockTestsByExamId(@PathVariable Long examId) {
        return mockTestServices.getMockTestsByExamId(examId);
    }

    @GetMapping("/getMockTestsByTestSeries/{testSeriesId}")
    @Operation(summary = "Get Mock Tests By Test Series ID", description = "Fetches all active mock tests belonging to a specific test series pack.")
    public BaseResponse<MockTestResponse> getMockTestsByTestSeriesId(@PathVariable Long testSeriesId) {
        return mockTestServices.getMockTestsByTestSeriesId(testSeriesId);
    }

    @GetMapping("/getMockTestsByType/{testType}")
    @Operation(summary = "Get Mock Tests By Test Type", description = "Fetches all mock tests by type (e.g. FULL_LENGTH, SECTIONAL, TOPIC_WISE).")
    public BaseResponse<MockTestResponse> getMockTestsByType(@PathVariable String testType) {
        return mockTestServices.getMockTestsByType(testType);
    }

    @DeleteMapping("/deleteMockTestById/{id}")
    @Operation(summary = "Delete (Deactivate) Mock Test By ID", description = "Deactivates a mock test by its ID.")
    public BaseResponse<String> deleteMockTestById(@PathVariable Long id) {
        return mockTestServices.deleteMockTestById(id);
    }

    @PostMapping("/submitResponse")
    @Operation(summary = "Submit Mock Test Paper Response (Batch)", description = "Submits all question responses for a mock test in a single request. Evaluates candidate answers, matches options, calculates marks, and saves under the logged-in candidate.")
    public BaseResponse<MockTestSubmissionResponse> submitMockTestResponse(@RequestBody MockTestSubmissionRequest request) {
        return mockTestServices.submitMockTest(request);
    }

    @GetMapping("/getResult/{attemptId}")
    @Operation(summary = "Get Mock Test Attempt Result", description = "Fetches the full result breakdown and question-by-question review for an attempt.")
    public BaseResponse<MockTestSubmissionResponse> getAttemptResult(@PathVariable Long attemptId) {
        return mockTestServices.getAttemptResult(attemptId);
    }

    @GetMapping({"/getLiveAirAnalysis", "/getLiveAirAnalysis/{mockTestId}"})
    @Operation(summary = "Get Live Mock Test AIR Rank & Analysis",
               description = "Returns All India Rank (AIR), percentile, predicted cutoff status, podium top 3, subject-wise scores vs topper, and leaderboard for a candidate who attempted the live mock test.")
    public BaseResponse<LiveAirAnalysisResponse> getLiveAirAnalysis(@PathVariable(required = false) Long mockTestId) {
        return mockTestServices.getLiveAirAnalysis(mockTestId);
    }

    @GetMapping("/getLiveLeaderboard/{mockTestId}")
    @Operation(summary = "Get Live Mock Test Complete Leaderboard",
               description = "Returns complete live mock test leaderboard filtered by ALL_INDIA, STATE, or BATCH with candidate rank.")
    public BaseResponse<LiveLeaderboardResponse> getLiveLeaderboard(
            @PathVariable Long mockTestId,
            @RequestParam(required = false, defaultValue = "ALL_INDIA") String filterType,
            @RequestParam(required = false) String state) {
        return mockTestServices.getLiveLeaderboard(mockTestId, filterType, state);
    }
}
