package com.parkinglot.domain.model.spot;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.model.vehicle.Parkable;

public abstract class ParkingSpot {
    private final String spotId;
    private final String floorId;
    private volatile boolean isOccupied;
    private volatile Parkable parkedVehicle;

    public ParkingSpot(String spotId, String floorId) {
        this.spotId = spotId;
        this.floorId = floorId;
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

    public String getFloorId() {
        return floorId;
    }

    public abstract SpotType getSpotType();

    public boolean isOccupied() {
        return isOccupied;
    }

    public Parkable getParkedVehicle() {
        return parkedVehicle;
    }

}
