package com.example.nachajeong.service;

import com.example.nachajeong.dto.AnalysisReportDetailDto;
import com.example.nachajeong.dto.VehicleBrandDto;
import com.example.nachajeong.dto.VehicleModelDto;
import com.example.nachajeong.repository.VehicleBrandRepository;
import com.example.nachajeong.repository.VehicleModelRepository;
import com.example.nachajeong.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleBrandRepository brandRepository;
    private final VehicleModelRepository modelRepository;

    // 1. 모든 제조사 목록 조회
    @Override
    @Transactional(readOnly = true)
    public List<VehicleBrandDto> getAllBrands() {
        // brandRepository를 사용하여 엔티티를 가져온 뒤 DTO로 변환
        return brandRepository.findAll().stream()
                .map(brand -> new VehicleBrandDto(brand.getBrandId(), brand.getBrandName()))
                .collect(Collectors.toList());
    }

    // 2. 특정 제조사의 모델 목록 조회
    @Override
    @Transactional(readOnly = true)
    public List<VehicleModelDto> getModelsByBrand(Long brandId) {
        // modelRepository의 findByBrand_BrandId 메서드 활용
        return modelRepository.findByBrand_BrandId(brandId).stream()
                .map(model -> new VehicleModelDto(model.getModelId(), model.getBrand().getBrandId(), model.getModelName()))
                .collect(Collectors.toList());
    }

    // 3. 설계한 리포트 상세 조회
    @Override
    @Transactional(readOnly = true)
    public AnalysisReportDetailDto getAnalysisReportDetail(Long requestId) {
        // 쿼리가 들어있는 vehicleRepository 호출
        return vehicleRepository.findReportDetailByRequestId(requestId)
                .orElseThrow(() -> new RuntimeException("해당 ID(" + requestId + ")의 리포트를 찾을 수 없습니다."));
    }
}