package com.parking.model;

import jakarta.persistence.*;

@Entity
@Table(name = "parking_slots")
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String slotNumber;   // e.g. "A-01"

    @Column(nullable = false)
    private String zone;         // e.g. "A", "B", "C"

    @Column(nullable = false)
    private String status;       // AVAILABLE, OCCUPIED, BLOCKED

    @Column
    private String vehicleNumber; // e.g. "TN09AB1234" when occupied

    @Column
    private String vehicleOwner;  // owner name when occupied

    // --- Constructors ---
    public ParkingSlot() {}

    public ParkingSlot(String slotNumber, String zone, String status) {
        this.slotNumber = slotNumber;
        this.zone = zone;
        this.status = status;
    }

    // --- Getters & Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSlotNumber() { return slotNumber; }
    public void setSlotNumber(String slotNumber) { this.slotNumber = slotNumber; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String vehicleNumber) { this.vehicleNumber = vehicleNumber; }

    public String getVehicleOwner() { return vehicleOwner; }
    public void setVehicleOwner(String vehicleOwner) { this.vehicleOwner = vehicleOwner; }
}
