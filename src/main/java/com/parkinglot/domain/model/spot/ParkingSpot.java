package com.parkinglot.domain.model.spot;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.model.vehicle.Parkable;

public class ParkingSpot {
    private final String spotId;
    private final String floorId;
    private final SpotType spotType;
    private volatile boolean isOccupied;
    private volatile Parkable parkedVehicle;


    public ParkingSpot(String spotId, String floorId, SpotType spotType) {
        this.spotId = spotId;
        this.floorId = floorId;
        this.spotType = spotType;
        this.isOccupied = false;
        this.parkedVehicle = null;
    }

    public synchronized boolean park(Parkable vehicle) {
        if (isOccupied) {
            return false;
        }
        this.parkedVehicle = vehicle;
        this.isOccupied = true;
        return true;
    }

    public synchronized boolean unPark() {
        if (!isOccupied) {
            return false;
        }
        this.parkedVehicle = null;
        this.isOccupied = false;
        return true;
    }

    public String getSpotId() {
        return spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public String getFloorId() {
        return floorId;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public Parkable getParkedVehicle() {
        return parkedVehicle;
    }

}
