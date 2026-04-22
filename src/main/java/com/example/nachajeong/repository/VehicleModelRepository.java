package com.example.nachajeong.repository;

import com.example.nachajeong.entity.VehicleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleModelRepository extends JpaRepository<VehicleModel, Long> {

    // 🌟 특정 제조사(brandId)에 속한 모델들만 리스트로 찾아오는 메서드
    List<VehicleModel> findByBrand_BrandId(Long brandId);

}