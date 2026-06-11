package com.parking.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String vehicleNumber;

    @Column(nullable = false)
    private String vehicleOwner;

    @Column(nullable = false)
    private String slotNumber;

    @Column(nullable = false)
    private String zone;

    @Column(nullable = false)
    private LocalDateTime checkIn;

    @Column
    private LocalDateTime checkOut;

    @Column(nullable = false)
    private String status; // ACTIVE, COMPLETED

    // --- Constructors ---
    public Booking() {}

    public Booking(String vehicleNumber, String vehicleOwner, String slotNumber, String zone) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleOwner = vehicleOwner;
        this.slotNumber = slotNumber;
        this.zone = zone;
        this.checkIn = LocalDateTime.now();
        this.status = "ACTIVE";
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getVehicleOwner() { return vehicleOwner; }
    public void setVehicleOwner(String vehicleOwner) { this.vehicleOwner = vehicleOwner; }

    public String getSlotNumber() { return slotNumber; }
    public void setSlotNumber(String slotNumber) { this.slotNumber = slotNumber; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public LocalDateTime getCheckIn() { return checkIn; }
    public void setCheckIn(LocalDateTime checkIn) { this.checkIn = checkIn; }

    public LocalDateTime getCheckOut() { return checkOut; }
    public void setCheckOut(LocalDateTime checkOut) { this.checkOut = checkOut; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
