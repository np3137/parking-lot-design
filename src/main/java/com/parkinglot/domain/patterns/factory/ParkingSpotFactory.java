package com.parkinglot.domain.patterns.factory;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.model.spot.CompactSpot;
import com.parkinglot.domain.model.spot.LargeSpot;
import com.parkinglot.domain.model.spot.ParkingSpot;

public class ParkingSpotFactory
{
    public static ParkingSpot createSpot(String spotId, String floorId, SpotType type)
    {
       return switch(type)
       {
         case COMPACT -> new CompactSpot(spotId, floorId);
         case LARGE -> new LargeSpot(spotId, floorId);
         default -> throw new IllegalArgumentException("Unsupported: "+ type);
       };
    }
}
