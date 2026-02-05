package com.parking.management.controller;

import com.parking.management.dto.ParkingResponseDto;
import com.parking.management.dto.VehicleEntryRequestDto;
import com.parking.management.dto.VehicleExitRequestDto;
import com.parking.management.entity.ParkingSlot;
import com.parking.management.entity.SlotStatus;
import com.parking.management.repository.ParkingSlotRepository;
import com.parking.management.service.ParkingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/parking")
@RequiredArgsConstructor
public class ParkingController {

    private final ParkingService parkingService;
    private final ParkingSlotRepository parkingSlotRepository;

    @PostMapping("/entry")
    public ResponseEntity<ParkingResponseDto> vehicleEntry(
            @Valid @RequestBody VehicleEntryRequestDto request) {

        ParkingResponseDto response = parkingService.vehicleEntry(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/exit")
    public ResponseEntity<ParkingResponseDto> vehicleExit(
            @Valid @RequestBody VehicleExitRequestDto request) {

        ParkingResponseDto response = parkingService.vehicleExit(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/available-slots")
    public ResponseEntity<List<ParkingSlot>> getAvailableSlots() {

        List<ParkingSlot> slots =
                parkingSlotRepository.findAll()
                        .stream()
                        .filter(slot -> slot.getStatus() == SlotStatus.AVAILABLE)
                        .toList();

        return ResponseEntity.ok(slots);
    }
}
