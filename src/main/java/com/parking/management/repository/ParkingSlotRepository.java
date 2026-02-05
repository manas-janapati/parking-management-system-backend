package com.parking.management.repository;

import com.parking.management.entity.ParkingSlot;
import com.parking.management.entity.SlotStatus;
import com.parking.management.entity.SlotType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {

    List<ParkingSlot> findBySlotTypeAndStatus(SlotType slotType, SlotStatus status);

    Optional<ParkingSlot> findBySlotNumber(String slotNumber);
}
