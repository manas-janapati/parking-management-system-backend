package com.parking.management.service.impl;

import com.parking.management.dto.ParkingResponseDto;
import com.parking.management.dto.VehicleEntryRequestDto;
import com.parking.management.dto.VehicleExitRequestDto;
import com.parking.management.entity.*;
import com.parking.management.exception.RecordNotFoundException;
import com.parking.management.exception.SlotNotAvailableException;
import com.parking.management.exception.VehicleAlreadyParkedException;
import com.parking.management.repository.*;
import com.parking.management.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ParkingServiceImpl implements ParkingService {

    private final VehicleRepository vehicleRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingRecordRepository parkingRecordRepository;

    @Override
    public ParkingResponseDto vehicleEntry(VehicleEntryRequestDto request) {

        parkingRecordRepository
                .findByVehicle_VehicleNumberAndExitTimeIsNull(request.getVehicleNumber())
                .ifPresent(r -> {
                    throw new VehicleAlreadyParkedException("Vehicle already parked");
                });

        Vehicle vehicle = vehicleRepository
                .findByVehicleNumber(request.getVehicleNumber())
                .orElseGet(() -> vehicleRepository.save(
                        Vehicle.builder()
                                .vehicleNumber(request.getVehicleNumber())
                                .vehicleType(request.getVehicleType())
                                .build()
                ));

        List<ParkingSlot> slots = parkingSlotRepository
                .findBySlotTypeAndStatus(vehicle.getVehicleType(), SlotStatus.AVAILABLE);

        if (slots.isEmpty()) {
            throw new SlotNotAvailableException("No slot available for " + vehicle.getVehicleType());
        }

        ParkingSlot slot = slots.get(0);
        slot.setStatus(SlotStatus.OCCUPIED);
        parkingSlotRepository.save(slot);

        ParkingRecord record = parkingRecordRepository.save(
                ParkingRecord.builder()
                        .vehicle(vehicle)
                        .slot(slot)
                        .entryTime(LocalDateTime.now())
                        .paymentStatus(false)
                        .build()
        );

        return ParkingResponseDto.builder()
                .vehicleNumber(vehicle.getVehicleNumber())
                .slotNumber(slot.getSlotNumber())
                .entryTime(record.getEntryTime())
                .message("Vehicle parked successfully")
                .build();
    }

    @Override
    public ParkingResponseDto vehicleExit(VehicleExitRequestDto request) {

        ParkingRecord record = parkingRecordRepository
                .findByVehicle_VehicleNumberAndExitTimeIsNull(request.getVehicleNumber())
                .orElseThrow(() -> new RecordNotFoundException("No active parking record found"));

        record.setExitTime(LocalDateTime.now());

        long hours = Math.max(1,
                Duration.between(record.getEntryTime(), record.getExitTime()).toHours()
        );

        double rate = switch (record.getVehicle().getVehicleType()) {
            case BIKE -> 20;
            case CAR -> 50;
            case TRUCK -> 80;
        };

        double amount = hours * rate;
        record.setAmount(amount);
        record.setPaymentStatus(true);

        ParkingSlot slot = record.getSlot();
        slot.setStatus(SlotStatus.AVAILABLE);
        parkingSlotRepository.save(slot);

        parkingRecordRepository.save(record);

        return ParkingResponseDto.builder()
                .vehicleNumber(record.getVehicle().getVehicleNumber())
                .slotNumber(slot.getSlotNumber())
                .entryTime(record.getEntryTime())
                .exitTime(record.getExitTime())
                .amount(amount)
                .message("Vehicle exited successfully")
                .build();
    }
}
