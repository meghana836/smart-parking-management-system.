package com.smartparking.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class ParkingRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true) private String ticketNumber;
 private String registrationNumber, ownerName, vehicleType, slotNumber;
 private int floorNumber;
 private LocalDateTime entryTime, exitTime;
 private double charge;
 private boolean active=true;
 protected ParkingRecord(){}
 public ParkingRecord(String ticket,String reg,String owner,String type,String slot,int floor,LocalDateTime entry){
 ticketNumber=ticket;registrationNumber=reg;ownerName=owner;vehicleType=type;slotNumber=slot;floorNumber=floor;entryTime=entry;
 }
 public Long getId(){return id;} public String getTicketNumber(){return ticketNumber;} public String getRegistrationNumber(){return registrationNumber;}
 public String getOwnerName(){return ownerName;} public String getVehicleType(){return vehicleType;} public String getSlotNumber(){return slotNumber;}
 public int getFloorNumber(){return floorNumber;} public LocalDateTime getEntryTime(){return entryTime;} public LocalDateTime getExitTime(){return exitTime;}
 public double getCharge(){return charge;} public boolean isActive(){return active;}
 public void close(LocalDateTime exit,double amount){exitTime=exit;charge=amount;active=false;}
}
