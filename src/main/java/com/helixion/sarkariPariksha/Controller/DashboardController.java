package com.helixion.sarkariPariksha.Controller;

import com.helixion.sarkariPariksha.Response.DashboardHeaderResponse;
import com.helixion.sarkariPariksha.Services.CandidateServices;
import com.helixion.sarkariPariksha.Utils.BaseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("Dashboard")
@Tag(name = "Dashboard Controller", description = "APIs for App Dashboard Overview and Header Statistics")
public class DashboardController {

    @Autowired
    private CandidateServices candidateServices;

    @GetMapping({"/getHeader", "/getCandidateHeader", "/getHeader/{candidateId}"})
    @Operation(summary = "Get Dashboard Header Profile & KPI Card",
               description = "Returns candidate avatar with active status, name, qualification badge, and the 4 metrics: Tests Attempted, Average Score, All India Rank, and Exam Target days.")
    public BaseResponse<DashboardHeaderResponse> getDashboardHeader(@PathVariable(required = false) Long candidateId) {
        if (candidateId != null) {
            return candidateServices.getDashboardHeaderByCandidateId(candidateId);
        }
        return candidateServices.getDashboardHeader();
    }
}
