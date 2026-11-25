package com.helixion.sarkariPariksha.Services;

import com.helixion.sarkariPariksha.Entity.CandidateProfile;
import com.helixion.sarkariPariksha.Request.CandidatesRequest;
import com.helixion.sarkariPariksha.Response.CandidateProfileResponse;
import com.helixion.sarkariPariksha.Response.DashboardHeaderResponse;
import com.helixion.sarkariPariksha.Utils.BaseResponse;

public interface CandidateServices {
    BaseResponse<CandidateProfile> saveCandidatesProfile(CandidatesRequest candidatesRequest);
    BaseResponse<CandidateProfileResponse> getCandidateProfileById(Long id);

    // Dashboard candidate header card with profile & 4 KPI metrics
    BaseResponse<DashboardHeaderResponse> getDashboardHeader();
    BaseResponse<DashboardHeaderResponse> getDashboardHeaderByCandidateId(Long candidateId);
}
