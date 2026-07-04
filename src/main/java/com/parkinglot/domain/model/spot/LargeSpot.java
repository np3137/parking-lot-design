package com.parkinglot.domain.model.spot;

import com.parkinglot.domain.enums.SpotType;

public class LargeSpot extends ParkingSpot
{
    public LargeSpot(String spotId, String floorId)
    {
        super(spotId, floorId);
    }

    public SpotType getSpotType()
    {
        return SpotType.LARGE;
    }
}
