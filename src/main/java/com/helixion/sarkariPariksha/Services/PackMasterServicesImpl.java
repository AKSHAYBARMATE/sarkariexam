package com.helixion.sarkariPariksha.Services;

import com.helixion.sarkariPariksha.Entity.PackFeature;
import com.helixion.sarkariPariksha.Entity.PackFeatureMapping;
import com.helixion.sarkariPariksha.Entity.PackMaster;
import com.helixion.sarkariPariksha.Repository.PackMasterRepository;
import com.helixion.sarkariPariksha.Response.PackMasterResponse;
import com.helixion.sarkariPariksha.Utils.BaseResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class PackMasterServicesImpl implements PackMasterServices {

    @Autowired
    private PackMasterRepository packMasterRepository;

    @Override
    @Transactional(readOnly = true)
    public BaseResponse<PackMasterResponse> getAllPacks() {
        BaseResponse<PackMasterResponse> baseResponse = new BaseResponse<>();
        try {
            List<PackMaster> packList = packMasterRepository.findByActiveTrue();
            List<PackMasterResponse> responseList = new ArrayList<>();

            for (PackMaster pack : packList) {
                responseList.add(mapToResponse(pack));
            }

            baseResponse.setStatus(1);
            baseResponse.setCode(200);
            baseResponse.setMessage("All active packs fetched successfully");
            baseResponse.setData(responseList);
        } catch (Exception e) {
            log.error("Exception in getAllPacks: ", e);
            baseResponse.setStatus(0);
            baseResponse.setCode(500);
            baseResponse.setMessage("Failed to fetch packs: " + e.getMessage());
            baseResponse.setData(null);
        }
        return baseResponse;
    }

    @Override
    @Transactional(readOnly = true)
    public BaseResponse<PackMasterResponse> getPackById(Long id) {
        BaseResponse<PackMasterResponse> baseResponse = new BaseResponse<>();
        try {
            if (id == null) {
                baseResponse.setStatus(0);
                baseResponse.setCode(400);
                baseResponse.setMessage("Pack ID cannot be null");
                return baseResponse;
            }

            Optional<PackMaster> packOpt = packMasterRepository.findByIdAndActiveTrue(id);
            if (packOpt.isEmpty()) {
                baseResponse.setStatus(0);
                baseResponse.setCode(404);
                baseResponse.setMessage("Pack not found with ID: " + id);
                return baseResponse;
            }

            baseResponse.setStatus(1);
            baseResponse.setCode(200);
            baseResponse.setMessage("Pack fetched successfully");
            baseResponse.setData(Collections.singletonList(mapToResponse(packOpt.get())));
        } catch (Exception e) {
            log.error("Exception in getPackById: ", e);
            baseResponse.setStatus(0);
            baseResponse.setCode(500);
            baseResponse.setMessage("Failed to fetch pack: " + e.getMessage());
            baseResponse.setData(null);
        }
        return baseResponse;
    }

    @Override
    @Transactional(readOnly = true)
    public BaseResponse<PackMasterResponse> getPackByCode(String packCode) {
        BaseResponse<PackMasterResponse> baseResponse = new BaseResponse<>();
        try {
            if (packCode == null || packCode.trim().isEmpty()) {
                baseResponse.setStatus(0);
                baseResponse.setCode(400);
                baseResponse.setMessage("Pack code cannot be empty");
                return baseResponse;
            }

            Optional<PackMaster> packOpt = packMasterRepository.findByPackCodeAndActiveTrue(packCode.trim());
            if (packOpt.isEmpty()) {
                baseResponse.setStatus(0);
                baseResponse.setCode(404);
                baseResponse.setMessage("Pack not found with code: " + packCode);
                return baseResponse;
            }

            baseResponse.setStatus(1);
            baseResponse.setCode(200);
            baseResponse.setMessage("Pack fetched successfully");
            baseResponse.setData(Collections.singletonList(mapToResponse(packOpt.get())));
        } catch (Exception e) {
            log.error("Exception in getPackByCode: ", e);
            baseResponse.setStatus(0);
            baseResponse.setCode(500);
            baseResponse.setMessage("Failed to fetch pack: " + e.getMessage());
            baseResponse.setData(null);
        }
        return baseResponse;
    }

    private PackMasterResponse mapToResponse(PackMaster pack) {
        List<PackMasterResponse.PackFeatureResponse> featureResponses = new ArrayList<>();
        if (pack.getFeatures() != null) {
            for (PackFeatureMapping mapping : pack.getFeatures()) {
                if (Boolean.TRUE.equals(mapping.getEnabled())) {
                    PackFeature f = mapping.getFeature();
                    featureResponses.add(PackMasterResponse.PackFeatureResponse.builder()
                            .id(mapping.getId())
                            .featureId(f != null ? f.getId() : null)
                            .featureCode(f != null ? f.getFeatureCode() : null)
                            .featureName(f != null ? f.getFeatureName() : null)
                            .description(f != null ? f.getDescription() : null)
                            .enabled(mapping.getEnabled())
                            .featureLimit(mapping.getFeatureLimit())
                            .build());
                }
            }
        }

        return PackMasterResponse.builder()
                .id(pack.getId())
                .packName(pack.getPackName())
                .packCode(pack.getPackCode())
                .description(pack.getDescription())
                .price(pack.getPrice())
                .discountPrice(pack.getDiscountPrice())
                .validityDays(pack.getValidityDays())
                .maxMockTests(pack.getMaxMockTests())
                .active(pack.getActive())
                .createdAt(pack.getCreatedAt())
                .features(featureResponses)
                .build();
    }
}
