package com.example.nachajeong.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleModelDto {
    private Long modelId;
    private Long brandId;
    private String modelName;

}