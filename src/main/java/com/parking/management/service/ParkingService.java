package com.parking.management.service;

import com.parking.management.dto.ParkingResponseDto;
import com.parking.management.dto.VehicleEntryRequestDto;
import com.parking.management.dto.VehicleExitRequestDto;

public interface ParkingService {

    ParkingResponseDto vehicleEntry(VehicleEntryRequestDto request);

    ParkingResponseDto vehicleExit(VehicleExitRequestDto request);
}
