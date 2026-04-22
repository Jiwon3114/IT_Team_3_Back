package com.example.nachajeong.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisReportDetailDto {

    // 1. 요청 및 유저 식별 (누구의 리포트인가?)
    private Long requestId;       // request_id
    private Long userId;          // user_id
    private String name;          // users 테이블의 name

    // 2. 이미지 정보 (어떤 사진을 분석했나?)
    private Long imageId;         // image_id
    private LocalDateTime uploadedAt; // uploaded_images의 uploaded_at

    // 3. AI 분류 결과 (중간 테이블 classification_results를 거쳐 가져온 마스터 정보)
    private Long classificationId; // classification_id
    private Long brandId;          // predicted_brand_id를 통해 조인한 brand_id
    private String brandName;      // vehicle_brands의 brand_name
    private Long modelId;          // predicted_model_id를 통해 조인한 model_id
    private String modelName;      // vehicle_models의 model_name

    // 4. 최종 예측 결과 (시세 및 신뢰도)
    private Long predictionId;     // prediction_id
    private BigDecimal predictedPrice; // predicted_price
    private BigDecimal confidenceScore; // confidence_score
    private LocalDateTime createdAt;    // price_predictions의 created_at

    // 5. 분석 당시 차량 상태 스냅샷 (매우 중요!)
    private String brandNameSnapshot; // brand_name_snapshot
    private String modelNameSnapshot; // model_name_snapshot
    private Integer modelYear;         // model_year
    private Integer mileage;           // mileage
}