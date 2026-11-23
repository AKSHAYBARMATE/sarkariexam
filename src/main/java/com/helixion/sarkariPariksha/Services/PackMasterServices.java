package com.helixion.sarkariPariksha.Services;

import com.helixion.sarkariPariksha.Response.PackMasterResponse;
import com.helixion.sarkariPariksha.Utils.BaseResponse;

public interface PackMasterServices {

    BaseResponse<PackMasterResponse> getAllPacks();

    BaseResponse<PackMasterResponse> getPackById(Long id);

    BaseResponse<PackMasterResponse> getPackByCode(String packCode);
}
