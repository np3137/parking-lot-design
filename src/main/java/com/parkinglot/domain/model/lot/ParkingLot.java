package com.parkinglot.domain.model.lot;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.model.floor.ParkingFloor;
import com.parkinglot.domain.model.spot.ParkingSpot;
import com.parkinglot.domain.model.ticket.ParkingTicket;
import com.parkinglot.domain.model.vehicle.Parkable;
import com.parkinglot.domain.patterns.strategy.pricing.PricingStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLot
{
   private static ParkingLot instance;
   private final List<ParkingFloor> floors;
   private final ConcurrentHashMap<String, ParkingFloor> spotToFloor;
   private final ConcurrentHashMap<String, ParkingTicket> activeTickets;

   private final AtomicInteger ticketIdGen;
   private final PricingStrategy pricingStrategy;

   private ParkingLot(PricingStrategy pricingStrategy, List<ParkingFloor>parkingFloors)
   {
        this.floors = parkingFloors;
        this.pricingStrategy = pricingStrategy;
        this.spotToFloor = new ConcurrentHashMap<>();
        this.activeTickets = new ConcurrentHashMap<>();
        this.ticketIdGen = new AtomicInteger(0);

        for(ParkingFloor floor : parkingFloors)
        {
            for(ParkingSpot spot : floor.getAllSpots())
            {
                spotToFloor.put(spot.getSpotId(), floor);
            }
        }
   }

   public static synchronized void initialize(PricingStrategy pricingStrategy, List<ParkingFloor>floors)
   {
      if(instance != null)
      {
          throw new IllegalStateException("Already Initialized");
      }
      if(floors == null || floors.isEmpty())
      {
          throw new IllegalArgumentException("Atleast one floor is required.");
      }
      instance = new ParkingLot(pricingStrategy, floors);
   }

   public static ParkingLot getInstance()
   {
      if(instance==null)
      {
          throw new IllegalStateException("Call initialize() first");
      }
      return instance;
   }

   public ParkingTicket park(Parkable vehicle)
   {
      Objects.requireNonNull(vehicle, "Vehicle cannot be null.");
      SpotType spotType = vehicle.getRequiredSpotType();

      for(ParkingFloor parkingFloor : floors)
      {
          ParkingSpot parkingSpot = parkingFloor.findAndOccupySpot(spotType, vehicle);
          if(parkingSpot!=null)
          {
             String ticketId =  "TicketId" + ticketIdGen.incrementAndGet();
             ParkingTicket parkingTicket = new ParkingTicket(ticketId, parkingSpot.getSpotId(),
                     spotType, vehicle.getLicensePlate(), LocalDateTime.now());
             activeTickets.put(ticketId, parkingTicket);
             return parkingTicket;
          }
      }
      throw new IllegalStateException("No available spot for " + spotType);
   }

   public double unpark(String ticketId)
   {
       Objects.requireNonNull(ticketId, "Ticket ID cannot be null.");
       ParkingTicket parkingTicket = activeTickets.remove(ticketId);
       if(parkingTicket == null)
       {
           throw new IllegalStateException("Invalid or already processed ticket: "+ ticketId);
       }

       ParkingFloor parkingFloor = spotToFloor.get(parkingTicket.getSpotId());
       if(parkingFloor == null)
       {
           throw new IllegalStateException("Spot mapping not found: " + parkingTicket.getSpotId());
       }

       boolean freed = parkingFloor.vacateSpot(parkingTicket.getSpotId());
       if (!freed)
       {
           throw new IllegalStateException("Failed to vacate spot: " + parkingTicket.getSpotId());
       }

       return pricingStrategy.calculatePrice(
               parkingTicket.getEntryTime(), LocalDateTime.now(), parkingTicket.getSpotType());
   }

    public Map<String, ParkingTicket> getActiveTickets()
    {
        return Map.copyOf(activeTickets);
    }
}
