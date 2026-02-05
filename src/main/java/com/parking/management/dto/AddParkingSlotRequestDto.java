package com.parking.management.dto;

import com.parking.management.entity.SlotType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddParkingSlotRequestDto {

    @NotBlank
    private String slotNumber;

    @NotNull
    private SlotType slotType;
}
