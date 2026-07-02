package com.parkinglot.domain.model.vehicle;

import com.parkinglot.domain.enums.VehicleType;

public class MotorCycle extends Vehicle
{
    public MotorCycle(String licenesePlate)
    {
        super(licenesePlate, VehicleType.MOTORCYCLE);
    }

    @Override
    public int getRequiredSpots()
    {
        return 1;
    }
}
