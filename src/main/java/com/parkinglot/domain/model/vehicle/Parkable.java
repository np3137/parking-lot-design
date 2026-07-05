package com.parkinglot.domain.model.vehicle;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.enums.VehicleType;

public interface Parkable {
    String getLicensePlate();

    VehicleType getVehicleType();

    SpotType getRequiredSpotType();
}
