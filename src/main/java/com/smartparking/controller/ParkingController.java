package com.smartparking.controller;

import com.smartparking.model.*;
import com.smartparking.service.ParkingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.Collections;
import java.util.List;

@Controller
public class ParkingController {
    private final ParkingService service;

    public ParkingController(ParkingService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
        // Seed the initial parking inventory before building the dashboard.
        service.seed();

        List<ParkingSlot> slotList = service.allSlots();
        if (slotList == null) {
            slotList = Collections.emptyList();
        }

        List<ParkingRecord> historyList = service.history();
        if (historyList == null) {
            historyList = Collections.emptyList();
        }

        model.addAttribute("slots", slotList);
        model.addAttribute("totalSlots", slotList.size());
        model.addAttribute("history", historyList);
        model.addAttribute("available", slotList.stream()
                .filter(slot -> slot.getStatus() == SlotStatus.AVAILABLE).count());
        model.addAttribute("occupied", slotList.stream()
                .filter(slot -> slot.getStatus() == SlotStatus.OCCUPIED).count());
        return "index";
    }

    @PostMapping("/entry")
    public String entry(@RequestParam String registration, @RequestParam String owner,
                        @RequestParam VehicleType type, RedirectAttributes redirect) {
        try {
            ParkingRecord record = service.checkIn(registration, owner, type);
            redirect.addFlashAttribute("success", "Vehicle checked in. Ticket: "
                    + record.getTicketNumber() + " | Slot: Floor " + record.getFloorNumber()
                    + " / " + record.getSlotNumber());
        } catch (Exception exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/exit")
    public String exit(@RequestParam String registration, RedirectAttributes redirect) {
        try {
            ParkingRecord record = service.checkOut(registration);
            redirect.addFlashAttribute("success", "Exit completed. Ticket "
                    + record.getTicketNumber() + " | Parking charge: ₹"
                    + String.format("%.2f", record.getCharge()));
        } catch (Exception exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/slots")
    public String addSlot(@RequestParam int floor, @RequestParam String number,
                          @RequestParam String category, RedirectAttributes redirect) {
        try {
            service.addSlot(floor, number, category);
            redirect.addFlashAttribute("success", "Parking slot added.");
        } catch (Exception exception) {
            redirect.addFlashAttribute("error", exception.getMessage());
        }
        return "redirect:/";
    }
}
