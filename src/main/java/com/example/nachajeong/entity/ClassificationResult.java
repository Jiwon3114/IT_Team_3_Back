package com.example.nachajeong.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "classification_results")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class ClassificationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long classificationId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "request_id", nullable = false, unique = true)
    private AnalysisRequest request;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "predicted_brand_id", nullable = false)
    private VehicleBrand predictedBrand;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "predicted_model_id", nullable = false)
    private VehicleModel predictedModel;

    @Column(nullable = false, precision = 5, scale = 4)
    private BigDecimal confidence;

    @Column(name = "top_k_json", columnDefinition = "TEXT")
    private String topKJson;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}