package com.helixion.sarkariPariksha.Controller;

import com.helixion.sarkariPariksha.Response.PackMasterResponse;
import com.helixion.sarkariPariksha.Services.PackMasterServices;
import com.helixion.sarkariPariksha.Utils.BaseResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("PackMaster")
@Tag(name = "PackMaster Controller", description = "APIs for Subscription Packs and Plans Management")
public class PackMasterController {

    @Autowired
    private PackMasterServices packMasterServices;

    @GetMapping({"/getAllPacks", "/getAllPackMaster", "/getAll"})
    @Operation(summary = "Get All Active Packs", description = "Fetches all active subscription packs along with their features, pricing, validity, and mock test limits.")
    public BaseResponse<PackMasterResponse> getAllPacks() {
        return packMasterServices.getAllPacks();
    }

    @GetMapping("/getPackById/{id}")
    @Operation(summary = "Get Pack By ID", description = "Fetches details of a specific pack by its ID.")
    public BaseResponse<PackMasterResponse> getPackById(@PathVariable Long id) {
        return packMasterServices.getPackById(id);
    }

    @GetMapping("/getPackByCode/{packCode}")
    @Operation(summary = "Get Pack By Code", description = "Fetches details of a specific pack by its unique pack code.")
    public BaseResponse<PackMasterResponse> getPackByCode(@PathVariable String packCode) {
        return packMasterServices.getPackByCode(packCode);
    }
}
