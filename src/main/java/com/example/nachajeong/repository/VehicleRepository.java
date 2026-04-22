package com.example.nachajeong.repository;

import com.example.nachajeong.dto.AnalysisReportDetailDto;
import com.example.nachajeong.entity.PricePrediction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<PricePrediction, Long> {

    @Query("SELECT new com.example.nachajeong.dto.AnalysisReportDetailDto(" +
            "r.requestId, u.userId, u.name, " +
            "img.imageId, img.uploadedAt, " +
            "c.classificationId, b.brandId, b.brandName, m.modelId, m.modelName, " +
            "p.predictionId, p.predictedPrice, p.confidenceScore, p.createdAt, " +
            "p.brandNameSnapshot, p.modelNameSnapshot, p.modelYear, p.mileage) " +
            "FROM PricePrediction p " +
            "JOIN p.request r " +
            "JOIN r.user u " +
            "JOIN r.image img " +
            "JOIN ClassificationResult c ON c.request.requestId = r.requestId " +
            "JOIN c.predictedBrand b " +
            "JOIN c.predictedModel m " +
            "WHERE r.requestId = :requestId")
    Optional<AnalysisReportDetailDto> findReportDetailByRequestId(@Param("requestId") Long requestId);
}