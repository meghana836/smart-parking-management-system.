package com.smartparking.model;
import jakarta.persistence.*;
@Entity
public class ParkingSlot {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private int floorNumber; private String slotNumber; private String category;
 @Enumerated(EnumType.STRING) private SlotStatus status=SlotStatus.AVAILABLE;
 protected ParkingSlot(){}
 public ParkingSlot(int floor,String number,String category){floorNumber=floor;slotNumber=number;this.category=category;}
 public Long getId(){return id;} public int getFloorNumber(){return floorNumber;} public String getSlotNumber(){return slotNumber;}
 public String getCategory(){return category;} public SlotStatus getStatus(){return status;}
 public void setStatus(SlotStatus s){status=s;}
}
