package com.example.nachajeong.dto; // 본인 프로젝트 패키지명으로 변경!

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class VehicleBrandDto {
    private Long brandId;
    private String brandName;
}