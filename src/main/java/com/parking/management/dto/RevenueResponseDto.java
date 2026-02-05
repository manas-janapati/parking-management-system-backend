package com.parking.management.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RevenueResponseDto {
    private Double totalRevenue;
    private Long totalVehicles;
}
