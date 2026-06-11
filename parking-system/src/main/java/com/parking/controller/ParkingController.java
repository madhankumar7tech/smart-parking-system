package com.parking.controller;

import com.parking.model.Booking;
import com.parking.model.ParkingSlot;
import com.parking.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ParkingController {

    @Autowired
    private ParkingService service;

    // GET all slots
    @GetMapping("/slots")
    public List<ParkingSlot> getAllSlots() {
        return service.getAllSlots();
    }

    // GET available slots
    @GetMapping("/slots/available")
    public List<ParkingSlot> getAvailable() {
        return service.getAvailableSlots();
    }

    // GET slots by zone
    @GetMapping("/slots/zone/{zone}")
    public List<ParkingSlot> getByZone(@PathVariable String zone) {
        return service.getSlotsByZone(zone.toUpperCase());
    }

    // GET dashboard stats
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        return service.getStats();
    }

    // POST park a car
    @PostMapping("/park")
    public ResponseEntity<Map<String, Object>> parkCar(@RequestBody Map<String, String> body) {
        String slotNumber = body.get("slotNumber");
        String vehicleNumber = body.get("vehicleNumber");
        String vehicleOwner = body.get("vehicleOwner");
        Map<String, Object> result = service.parkCar(slotNumber, vehicleNumber, vehicleOwner);
        return ResponseEntity.ok(result);
    }

    // POST remove a car
    @PostMapping("/checkout/{slotNumber}")
    public ResponseEntity<Map<String, Object>> removeCar(@PathVariable String slotNumber) {
        Map<String, Object> result = service.removeCar(slotNumber);
        return ResponseEntity.ok(result);
    }

    // POST block/unblock a slot
    @PostMapping("/block/{slotNumber}")
    public ResponseEntity<Map<String, Object>> toggleBlock(@PathVariable String slotNumber) {
        Map<String, Object> result = service.toggleBlock(slotNumber);
        return ResponseEntity.ok(result);
    }

    // GET all bookings
    @GetMapping("/bookings")
    public List<Booking> getAllBookings() {
        return service.getAllBookings();
    }

    // GET active bookings
    @GetMapping("/bookings/active")
    public List<Booking> getActiveBookings() {
        return service.getActiveBookings();
    }
}
