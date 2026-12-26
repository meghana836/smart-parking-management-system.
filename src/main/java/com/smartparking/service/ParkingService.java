package com.smartparking.service;
import com.smartparking.exception.*;
import com.smartparking.model.*;
import com.smartparking.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*; import java.util.*;
@Service
public class ParkingService implements ParkingOperations, RecordStore<ParkingRecord> {
 private final ParkingSlotRepository slots; private final ParkingRecordRepository records; private final VehicleRepository vehicles;
 public ParkingService(ParkingSlotRepository s,ParkingRecordRepository r,VehicleRepository v){slots=s;records=r;vehicles=v;}
 private String category(VehicleType t){return switch(t){case TWO_WHEELER->"TWO_WHEELER";case FOUR_WHEELER->"FOUR_WHEELER";case HEAVY->"HEAVY";};}
 private Vehicle newVehicle(String reg,String owner,VehicleType type){return switch(type){
 case TWO_WHEELER->new TwoWheeler(reg,owner); case FOUR_WHEELER->new FourWheeler(reg,owner); case HEAVY->new HeavyVehicle(reg,owner);};}
 @Override @Transactional
 public synchronized ParkingRecord checkIn(String registration,String owner,VehicleType type){
  if(registration==null || registration.isBlank()) throw new IllegalArgumentException("Enter a vehicle registration number.");
  if(owner==null || owner.isBlank()) throw new IllegalArgumentException("Enter the vehicle owner name.");
  if(type==null) throw new IllegalArgumentException("Choose a vehicle category.");
  String reg=registration.trim().toUpperCase(Locale.ROOT);
  if(records.findFirstByRegistrationNumberAndActiveTrue(reg).isPresent()) throw new IllegalArgumentException("This vehicle is already parked.");
  List<ParkingSlot> available=slots.findByCategoryAndStatusOrderByFloorNumberAscSlotNumberAsc(category(type),SlotStatus.AVAILABLE);
  if(available.isEmpty()) throw new ParkingCapacityException("No available "+type+" slots. Parking capacity is full for this category.");
  ParkingSlot slot=available.get(0); slot.setStatus(SlotStatus.OCCUPIED); slots.save(slot);
  if(!vehicles.existsByRegistrationNumber(reg)) vehicles.save(newVehicle(reg,owner,type));
  String ticket="PK-"+UUID.randomUUID().toString().substring(0,8).toUpperCase(Locale.ROOT);
  return records.save(new ParkingRecord(ticket,reg,owner,type.name(),slot.getSlotNumber(),slot.getFloorNumber(),LocalDateTime.now()));
 }
 @Override @Transactional
 public synchronized ParkingRecord checkOut(String registration){
  if(registration==null || registration.isBlank()) throw new IllegalArgumentException("Enter a vehicle registration number.");
  String reg=registration.trim().toUpperCase(Locale.ROOT);
  ParkingRecord record=records.findFirstByRegistrationNumberAndActiveTrue(reg).orElseThrow(()->new IllegalArgumentException("No active parking ticket found for this registration number."));
  LocalDateTime exit=LocalDateTime.now(); long minutes=Math.max(1,Duration.between(record.getEntryTime(),exit).toMinutes());
  long hours=(long)Math.ceil(minutes/60.0);
  double rate=switch(VehicleType.valueOf(record.getVehicleType())){case TWO_WHEELER->20;case FOUR_WHEELER->40;case HEAVY->80;};
  double fee=hours*rate;
  ParkingSlot slot=slots.findFirstBySlotNumberAndFloorNumberOrderByIdAsc(record.getSlotNumber(),record.getFloorNumber())
    .orElseThrow(()->new InvalidSlotException("Allocated slot no longer exists."));
  slot.setStatus(SlotStatus.AVAILABLE); slots.save(slot); record.close(exit,fee); return records.save(record);
 }
 @Override public List<ParkingRecord> history(){return records.findAllByOrderByEntryTimeDesc();}
 public List<ParkingSlot> allSlots(){return slots.findAll();}
 public long occupiedCount(){return slots.findByStatus(SlotStatus.OCCUPIED).size();}
 public long availableCount(){return slots.findByStatus(SlotStatus.AVAILABLE).size();}
 @Transactional public void addSlot(int floor,String number,String category){
  if(slots.findBySlotNumberAndFloorNumber(number,floor).isPresent()) throw new IllegalArgumentException("That floor and slot number already exists.");
  slots.save(new ParkingSlot(floor,number,category));
 }
 @Transactional public void seed(){
  if(slots.count()>0)return;
  for(int i=1;i<=2;i++){
   for(int n=1;n<=8;n++) slots.save(new ParkingSlot(i,"B"+n,"TWO_WHEELER"));
   for(int n=1;n<=12;n++) slots.save(new ParkingSlot(i,"C"+n,"FOUR_WHEELER"));
   for(int n=1;n<=3;n++) slots.save(new ParkingSlot(i,"H"+n,"HEAVY"));
  }
 }
}
