package com.helixion.sarkariPariksha.Response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PackMasterResponse {

    private Long id;
    private String packName;
    private String packCode;
    private String description;
    private BigDecimal price;
    private BigDecimal discountPrice;
    private Integer validityDays;
    private Integer maxMockTests;
    private Boolean active;
    private Date createdAt;

    // Associated features for this pack
    private List<PackFeatureResponse> features;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PackFeatureResponse {
        private Long id;
        private Long featureId;
        private String featureCode;
        private String featureName;
        private String description;
        private Boolean enabled;
        private Integer featureLimit;
    }
}
