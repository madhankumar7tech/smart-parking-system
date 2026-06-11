package com.parking.config;

import com.parking.model.ParkingSlot;
import com.parking.repository.ParkingSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ParkingSlotRepository repo;

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return; // don't re-seed on restart

        String[] zones = {"A", "B", "C"};
        int slotsPerZone = 8;

        for (String zone : zones) {
            for (int i = 1; i <= slotsPerZone; i++) {
                String slotNum = zone + "-" + String.format("%02d", i);
                String status = "AVAILABLE";

                // Seed a few as occupied for demo
                if ((zone.equals("A") && (i == 2 || i == 5 || i == 7)) ||
                    (zone.equals("B") && (i == 1 || i == 3 || i == 6)) ||
                    (zone.equals("C") && (i == 4 || i == 8))) {
                    status = "OCCUPIED";
                }
                // Seed one blocked slot
                if (zone.equals("C") && i == 2) {
                    status = "BLOCKED";
                }

                ParkingSlot slot = new ParkingSlot(slotNum, zone, status);
                if ("OCCUPIED".equals(status)) {
                    slot.setVehicleNumber("TN0" + i + zone + "00" + i);
                    slot.setVehicleOwner("Demo Owner " + i);
                }
                repo.save(slot);
            }
        }

        System.out.println("✅ Parking slots initialized: 24 slots (A, B, C zones)");
    }
}
