package com.parking.management.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleExitRequestDto {

    @NotBlank
    private String vehicleNumber;
}
