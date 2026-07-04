package com.parkinglot.domain.model.vehicle;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.enums.VehicleType;

import java.util.Objects;

public abstract class Vehicle implements Parkable
{
    private final String licensePlate;
    private final VehicleType vehicleType;

    protected Vehicle(String licensePlate, VehicleType vehicleType) {
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public abstract SpotType getRequiredSpotType();

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(licensePlate, vehicle.getLicensePlate());
    }

    @Override
    public int hashCode() {
        return Objects.hash(licensePlate);
    }
}
/*
How equals() and hashCode() works?

Set<Product>wareHouse = new HashSet<>();
Product p1 = new Product(501, "Laptop");
Product p2 = new Product(501, "Laptop");
Product p3 = new Product(502, "Smartphone");

wareHouse.add(p1);
wareHouse.add(p2);
wareHouse.add(p3);

wareHouse.size() = 2
*/
