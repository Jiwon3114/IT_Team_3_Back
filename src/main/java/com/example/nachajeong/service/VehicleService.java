package com.example.nachajeong.service;

import com.example.nachajeong.dto.AnalysisReportDetailDto;
import com.example.nachajeong.dto.VehicleBrandDto;
import com.example.nachajeong.dto.VehicleModelDto;
import java.util.List;

public interface VehicleService {
    // 기존 기능들
    List<VehicleBrandDto> getAllBrands();
    List<VehicleModelDto> getModelsByBrand(Long brandId);

    // 🌟 새로운 약속: 리포트 상세 조회
    AnalysisReportDetailDto getAnalysisReportDetail(Long requestId);
}