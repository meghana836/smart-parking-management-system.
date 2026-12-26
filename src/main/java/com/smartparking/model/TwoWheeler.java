package com.smartparking.model;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
@Entity @DiscriminatorValue("TWO_WHEELER")
public class TwoWheeler extends Vehicle {
 protected TwoWheeler() {}
 public TwoWheeler(String r,String o){super(r,o,VehicleType.TWO_WHEELER);}
}
