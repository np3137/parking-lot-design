package com.parkinglot.domain.model.vehicle;

import com.parkinglot.domain.enums.VehicleType;

public class Car extends Vehicle
{
    public Car(String licensePlate)
    {
        super(licensePlate, VehicleType.CAR);
    }

    @Override
    public int getRequiredSpots()
    {
        return 1;
    }
}
