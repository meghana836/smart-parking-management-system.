package com.smartparking.repo;
import com.smartparking.model.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot,Long> {
 List<ParkingSlot> findByStatus(SlotStatus status);
 List<ParkingSlot> findByCategoryAndStatusOrderByFloorNumberAscSlotNumberAsc(String category,SlotStatus status);
 Optional<ParkingSlot> findBySlotNumberAndFloorNumber(String slotNumber,int floorNumber);
 Optional<ParkingSlot> findFirstBySlotNumberAndFloorNumberOrderByIdAsc(String slotNumber,int floorNumber);
}
