package com.smartparking.model;
import jakarta.persistence.*;
@Entity @Inheritance(strategy=InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="vehicle_kind")
public abstract class Vehicle {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false, unique=true) private String registrationNumber;
 private String ownerName;
 @Enumerated(EnumType.STRING) private VehicleType vehicleType;
 protected Vehicle() {}
 protected Vehicle(String reg, String owner, VehicleType type) { registrationNumber=reg; ownerName=owner; vehicleType=type; }
 public Long getId(){return id;} public String getRegistrationNumber(){return registrationNumber;}
 public String getOwnerName(){return ownerName;} public VehicleType getVehicleType(){return vehicleType;}
 public void setRegistrationNumber(String v){registrationNumber=v;} public void setOwnerName(String v){ownerName=v;}
}
