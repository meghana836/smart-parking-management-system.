package com.smartparking.controller;
import com.smartparking.model.*; import com.smartparking.service.ParkingService; import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class ParkingController {
 private final ParkingService service;
 public ParkingController(ParkingService s){service=s;service.seed();}
 @GetMapping("/") public String home(Model m){
  m.addAttribute("slots",service.allSlots());m.addAttribute("history",service.history());
  m.addAttribute("available",service.availableCount());m.addAttribute("occupied",service.occupiedCount());return "index";
 }
 @PostMapping("/entry") public String entry(@RequestParam String registration,@RequestParam String owner,@RequestParam VehicleType type,RedirectAttributes ra){
  try{ParkingRecord r=service.checkIn(registration,owner,type);ra.addFlashAttribute("success","Vehicle checked in. Ticket: "+r.getTicketNumber()+" | Slot: Floor "+r.getFloorNumber()+" / "+r.getSlotNumber());}
  catch(Exception e){ra.addFlashAttribute("error",e.getMessage());}return "redirect:/";
 }
 @PostMapping("/exit") public String exit(@RequestParam String registration,RedirectAttributes ra){
  try{ParkingRecord r=service.checkOut(registration);ra.addFlashAttribute("success","Exit completed. Ticket "+r.getTicketNumber()+" | Parking charge: ₹"+String.format("%.2f",r.getCharge()));}
  catch(Exception e){ra.addFlashAttribute("error",e.getMessage());}return "redirect:/";
 }
 @PostMapping("/slots") public String addSlot(@RequestParam int floor,@RequestParam String number,@RequestParam String category,RedirectAttributes ra){
  try{service.addSlot(floor,number,category);ra.addFlashAttribute("success","Parking slot added.");}
  catch(Exception e){ra.addFlashAttribute("error",e.getMessage());}return "redirect:/";
 }
}
