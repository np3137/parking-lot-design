package com.parkinglot.domain.model.vehicle;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.enums.VehicleType;

public class Truck extends Vehicle
{
    public Truck(String licensePlate)
    {
        super(licensePlate, VehicleType.TRUCK);
    }

    @Override
    public SpotType getRequiredSpotType()
    {
        return SpotType.LARGE;
    }
}
