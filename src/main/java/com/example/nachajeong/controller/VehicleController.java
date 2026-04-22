package com.example.nachajeong.controller;

import com.example.nachajeong.dto.AnalysisReportDetailDto;
import com.example.nachajeong.dto.VehicleBrandDto;
import com.example.nachajeong.dto.VehicleModelDto;
import com.example.nachajeong.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // 리액트 연동 허용
public class VehicleController {

    // 🌟구현체가 아닌 인터페이스 타입을 주입받음
    private final VehicleService vehicleService;

    // 1. 제조사 목록 API (DB 데이터 반환)
    @GetMapping("/brands")
    public ResponseEntity<List<VehicleBrandDto>> getBrands() {
        return ResponseEntity.ok(vehicleService.getAllBrands());
    }

    // 2. 모델 목록 API (DB 데이터 반환)
    @GetMapping("/models")
    public ResponseEntity<List<VehicleModelDto>> getModels(@RequestParam Long brandId) {
        return ResponseEntity.ok(vehicleService.getModelsByBrand(brandId));
    }

    // 3. 분석 상세 리포트 API (핵심!)
    // 리액트의 fetchResultDetail(id) 요청을 여기서 처리
    @GetMapping("/results/{id}")
    public ResponseEntity<AnalysisReportDetailDto> getResultDetail(@PathVariable("id") Long id) {
        // 서비스 인터페이스를 통해 지철 씨가 짠 조인 쿼리 결과물을 가져옴
        AnalysisReportDetailDto reportDetail = vehicleService.getAnalysisReportDetail(id);
        return ResponseEntity.ok(reportDetail);
    }

}