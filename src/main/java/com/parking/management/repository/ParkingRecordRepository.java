package com.parking.management.repository;

import com.parking.management.entity.ParkingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ParkingRecordRepository extends JpaRepository<ParkingRecord, Long> {

    Optional<ParkingRecord> findByVehicle_VehicleNumberAndExitTimeIsNull(String vehicleNumber);
}
