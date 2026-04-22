package com.example.nachajeong.repository;

import com.example.nachajeong.entity.VehicleBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleBrandRepository extends JpaRepository<VehicleBrand, Long> {
    // 모든 제조사 목록은 JpaRepository가 기본 제공하는 findAll()을 사용함
}