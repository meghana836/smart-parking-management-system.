package com.smartparking.service;
import com.smartparking.model.*;
public interface ParkingOperations {
 ParkingRecord checkIn(String registration,String owner,VehicleType type);
 ParkingRecord checkOut(String registration);
}
