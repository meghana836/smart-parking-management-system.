package com.smartparking.model;
import jakarta.persistence.DiscriminatorValue;
@Entity @DiscriminatorValue("FOUR_WHEELER")
public class FourWheeler extends Vehicle {
 protected FourWheeler() {}
 public FourWheeler(String r,String o){super(r,o,VehicleType.FOUR_WHEELER);}
}
