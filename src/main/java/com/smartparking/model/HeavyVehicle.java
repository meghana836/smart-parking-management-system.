package com.smartparking.model;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
@Entity @DiscriminatorValue("HEAVY")
public class HeavyVehicle extends Vehicle {
 protected HeavyVehicle() {}
 public HeavyVehicle(String r,String o){super(r,o,VehicleType.HEAVY);}
}
