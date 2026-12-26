package com.smartparking.repo;
import com.smartparking.model.ParkingRecord; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface ParkingRecordRepository extends JpaRepository<ParkingRecord,Long> {
 Optional<ParkingRecord> findFirstByRegistrationNumberAndActiveTrue(String registrationNumber);
 List<ParkingRecord> findAllByOrderByEntryTimeDesc();
 long countByActiveTrue();
}
