package com.parking.management.service;

import com.parking.management.dto.AddParkingSlotRequestDto;
import com.parking.management.dto.RevenueResponseDto;

public interface AdminService {

    void addParkingSlot(AddParkingSlotRequestDto request);

    RevenueResponseDto getTodayRevenue();
}

