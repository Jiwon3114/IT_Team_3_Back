package com.example.nachajeong.entity;

import com.fasterxml.jackson.annotation.JsonIgnore; // 🌟 무한루프 방지를 위해 추가된 임포트
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vehicle_models", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"brand_id", "model_name"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class VehicleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long modelId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id", nullable = false)
    @JsonIgnore // 🌟 여기서 순환 참조(무한 루프) 고리를 딱 끊어줌!
    private VehicleBrand brand;

    @Column(name = "model_name", nullable = false, length = 100)
    private String modelName;

}