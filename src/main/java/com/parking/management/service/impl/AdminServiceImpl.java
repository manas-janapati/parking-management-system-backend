package com.parking.management.service.impl;

import com.parking.management.dto.AddParkingSlotRequestDto;
import com.parking.management.dto.RevenueResponseDto;
import com.parking.management.entity.ParkingRecord;
import com.parking.management.entity.ParkingSlot;
import com.parking.management.entity.SlotStatus;
import com.parking.management.exception.RecordNotFoundException;
import com.parking.management.repository.ParkingRecordRepository;
import com.parking.management.repository.ParkingSlotRepository;
import com.parking.management.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingRecordRepository parkingRecordRepository;

    @Override
    public void addParkingSlot(AddParkingSlotRequestDto request) {

        ParkingSlot slot = ParkingSlot.builder()
                .slotNumber(request.getSlotNumber())
                .slotType(request.getSlotType())
                .status(SlotStatus.AVAILABLE)
                .build();

        parkingSlotRepository.save(slot);
    }

    @Override
    public RevenueResponseDto getTodayRevenue() {

        LocalDateTime startOfDay = LocalDate.now().atStartOfDay();
        LocalDateTime endOfDay = LocalDate.now().atTime(23, 59, 59);

        List<ParkingRecord> records =
                parkingRecordRepository.findAll().stream()
                        .filter(r ->
                                r.getExitTime() != null &&
                                        r.getExitTime().isAfter(startOfDay) &&
                                        r.getExitTime().isBefore(endOfDay)
                        )
                        .toList();

        if (records.isEmpty()) {
            throw new RecordNotFoundException("No records found for today");
        }

        double revenue = records.stream()
                .mapToDouble(ParkingRecord::getAmount)
                .sum();

        return RevenueResponseDto.builder()
                .totalRevenue(revenue)
                .totalVehicles((long) records.size())
                .build();
    }
}

