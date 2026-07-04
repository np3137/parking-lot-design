package com.parkinglot.domain.model.vehicle;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.enums.VehicleType;

public class MotorCycle extends Vehicle
{
    public MotorCycle(String licenesePlate)
    {
        super(licenesePlate, VehicleType.MOTORCYCLE);
    }

    @Override
    public SpotType getRequiredSpotType()
    {
        return SpotType.MOTORCYCLE;
    }
}
