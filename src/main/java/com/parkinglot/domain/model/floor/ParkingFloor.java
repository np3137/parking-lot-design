package com.parkinglot.domain.model.floor;

import com.parkinglot.domain.enums.SpotType;
import com.parkinglot.domain.model.spot.ParkingSpot;
import com.parkinglot.domain.model.vehicle.Parkable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

public class ParkingFloor
{
   private final String floorId;
   private final int floorNumber;

   private final Map<String, ParkingSpot> spotMap = new ConcurrentHashMap<>();
   private final Map<SpotType, Queue<ParkingSpot>> freeSpotPool = new ConcurrentHashMap<>();

   public ParkingFloor(String floorId, int floorNumber, List<ParkingSpot> parkingSpots)
   {
       this.floorId = floorId;
       this.floorNumber = floorNumber;

       for(SpotType spotType : SpotType.values())
       {
           freeSpotPool.put(spotType, new ConcurrentLinkedQueue<>());
       }

       if(parkingSpots != null)
       {
          for(ParkingSpot spot : parkingSpots)
          {
              spotMap.put(spot.getSpotId(), spot);
              if(spot.isOccupied())
              {
                 freeSpotPool.get(spot.getSpotType()).offer(spot);
              }
          }
       }
   }

   public ParkingSpot findAndOccupySpot(SpotType type, Parkable vehicle)
   {
      Queue<ParkingSpot>spotQueue = freeSpotPool.get(type);

      if(spotQueue == null)
      {
         return null;
      }

      while(!spotQueue.isEmpty())
      {
         ParkingSpot candidate = spotQueue.peek();
         if(candidate == null)
         {
            spotQueue.poll();
            continue;
         }

         if(candidate.park(vehicle))
         {
            spotQueue.poll();
            return candidate;
         }
         else
         {
            spotQueue.poll();
         }
      }
      return null;
   }

   public boolean vacateSpot(String spotId)
   {
      ParkingSpot parkingSpot = spotMap.get(spotId);
      if(parkingSpot != null && parkingSpot.unPark())
      {
         freeSpotPool.get(parkingSpot.getSpotType()).offer(parkingSpot);
         return true;
      }
      return false;
   }

   public long getAvailableCount(SpotType type)
   {
      Queue<ParkingSpot> pool = freeSpotPool.get(type);
      return pool != null ? pool.size() : 0;
   }

   public boolean hasAvailableSpot(SpotType type)
   {
      Queue<ParkingSpot> pool = freeSpotPool.get(type);
      return pool != null && !pool.isEmpty();
   }

   public String getFloorId()
   {
      return floorId;
   }

   public int getFloorNumber()
   {
      return floorNumber;
   }

   public List<ParkingSpot> getAllSpots()
   {
      return Collections.unmodifiableList(new ArrayList<>(spotMap.values()));
   }
}
/*
for(Map.Entry<String, ParkingSpot>entry : spotMap.entrySet())
{
    String spotId = entry.getKey();
    ParkingSpot parkingSpot = entry.getValue();
}
*/