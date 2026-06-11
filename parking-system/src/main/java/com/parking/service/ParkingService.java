package com.parking.service;

import com.parking.model.Booking;
import com.parking.model.ParkingSlot;
import com.parking.repository.BookingRepository;
import com.parking.repository.ParkingSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class ParkingService {

    @Autowired
    private ParkingSlotRepository slotRepo;

    @Autowired
    private BookingRepository bookingRepo;

    // ─── Get All Slots ───────────────────────────────────────────
    public List<ParkingSlot> getAllSlots() {
        return slotRepo.findAll();
    }

    // ─── Get Slots by Zone ───────────────────────────────────────
    public List<ParkingSlot> getSlotsByZone(String zone) {
        return slotRepo.findByZone(zone);
    }

    // ─── Get Available Slots ─────────────────────────────────────
    public List<ParkingSlot> getAvailableSlots() {
        return slotRepo.findByStatus("AVAILABLE");
    }

    // ─── Dashboard Stats ─────────────────────────────────────────
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("total", slotRepo.count());
        stats.put("available", slotRepo.countByStatus("AVAILABLE"));
        stats.put("occupied", slotRepo.countByStatus("OCCUPIED"));
        stats.put("blocked", slotRepo.countByStatus("BLOCKED"));
        return stats;
    }

    // ─── Park a Car (Check-In) ────────────────────────────────────
    public Map<String, Object> parkCar(String slotNumber, String vehicleNumber, String vehicleOwner) {
        Map<String, Object> result = new HashMap<>();
        ParkingSlot slot = slotRepo.findBySlotNumber(slotNumber);

        if (slot == null) {
            result.put("success", false);
            result.put("message", "Slot not found: " + slotNumber);
            return result;
        }
        if (!"AVAILABLE".equals(slot.getStatus())) {
            result.put("success", false);
            result.put("message", "Slot " + slotNumber + " is " + slot.getStatus());
            return result;
        }

        // Update slot
        slot.setStatus("OCCUPIED");
        slot.setVehicleNumber(vehicleNumber.toUpperCase());
        slot.setVehicleOwner(vehicleOwner);
        slotRepo.save(slot);

        // Create booking
        Booking booking = new Booking(vehicleNumber.toUpperCase(), vehicleOwner, slotNumber, slot.getZone());
        bookingRepo.save(booking);

        result.put("success", true);
        result.put("message", "Car parked successfully in slot " + slotNumber);
        result.put("bookingId", booking.getId());
        result.put("checkIn", booking.getCheckIn().toString());
        return result;
    }

    // ─── Remove a Car (Check-Out) ─────────────────────────────────
    public Map<String, Object> removeCar(String slotNumber) {
        Map<String, Object> result = new HashMap<>();
        ParkingSlot slot = slotRepo.findBySlotNumber(slotNumber);

        if (slot == null) {
            result.put("success", false);
            result.put("message", "Slot not found");
            return result;
        }
        if (!"OCCUPIED".equals(slot.getStatus())) {
            result.put("success", false);
            result.put("message", "Slot is not occupied");
            return result;
        }

        // Complete booking
        Booking booking = bookingRepo.findBySlotNumberAndStatus(slotNumber, "ACTIVE");
        if (booking != null) {
            booking.setStatus("COMPLETED");
            booking.setCheckOut(LocalDateTime.now());
            bookingRepo.save(booking);
        }

        // Free the slot
        String vehicleNum = slot.getVehicleNumber();
        slot.setStatus("AVAILABLE");
        slot.setVehicleNumber(null);
        slot.setVehicleOwner(null);
        slotRepo.save(slot);

        result.put("success", true);
        result.put("message", "Vehicle " + vehicleNum + " checked out from slot " + slotNumber);
        return result;
    }

    // ─── Toggle Block/Unblock ─────────────────────────────────────
    public Map<String, Object> toggleBlock(String slotNumber) {
        Map<String, Object> result = new HashMap<>();
        ParkingSlot slot = slotRepo.findBySlotNumber(slotNumber);
        if (slot == null) {
            result.put("success", false);
            result.put("message", "Slot not found");
            return result;
        }
        if ("OCCUPIED".equals(slot.getStatus())) {
            result.put("success", false);
            result.put("message", "Cannot block an occupied slot");
            return result;
        }
        slot.setStatus("BLOCKED".equals(slot.getStatus()) ? "AVAILABLE" : "BLOCKED");
        slotRepo.save(slot);
        result.put("success", true);
        result.put("message", "Slot " + slotNumber + " is now " + slot.getStatus());
        return result;
    }

    // ─── All Bookings ─────────────────────────────────────────────
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    // ─── Active Bookings ──────────────────────────────────────────
    public List<Booking> getActiveBookings() {
        return bookingRepo.findByStatus("ACTIVE");
    }
}
