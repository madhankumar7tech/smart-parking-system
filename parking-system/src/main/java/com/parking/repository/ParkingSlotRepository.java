package com.parking.repository;

import com.parking.model.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByZone(String zone);
    List<ParkingSlot> findByStatus(String status);
    ParkingSlot findBySlotNumber(String slotNumber);
    long countByStatus(String status);
}
