package com.smartparking.model;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
@Entity @DiscriminatorValue("FOUR_WHEELER")
public class FourWheeler extends Vehicle {
 protected FourWheeler() {}
 public FourWheeler(String r,String o){super(r,o,VehicleType.FOUR_WHEELER);}
}
