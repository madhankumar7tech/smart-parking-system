package com.parking.repository;

import com.parking.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStatus(String status);
    List<Booking> findByVehicleNumber(String vehicleNumber);
    Booking findBySlotNumberAndStatus(String slotNumber, String status);
}
