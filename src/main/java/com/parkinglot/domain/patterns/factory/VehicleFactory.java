package com.parkinglot.domain.patterns.factory;

import com.parkinglot.domain.enums.VehicleType;
import com.parkinglot.domain.model.vehicle.Car;
import com.parkinglot.domain.model.vehicle.MotorCycle;
import com.parkinglot.domain.model.vehicle.Truck;
import com.parkinglot.domain.model.vehicle.Vehicle;

public class VehicleFactory
{
   public static Vehicle createVehicle(String licensePlate, VehicleType vehicleType)
   {
       return switch(vehicleType)
       {
           case CAR -> new Car(licensePlate);
           case TRUCK -> new Truck(licensePlate);
           case MOTORCYCLE -> new MotorCycle(licensePlate);
           default -> throw new IllegalArgumentException("Unsupported: "+vehicleType);
       };
   }
}
