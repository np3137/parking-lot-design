package com.parkinglot.domain.model.ticket;

import com.parkinglot.domain.enums.SpotType;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicReference;

public class ParkingTicket
{
   private final String ticketId;
   private final String spotId;
   private final SpotType spotType;
   private final String licensePlate;
   private final LocalDateTime entryTime;

   private volatile double amount;
   private final AtomicReference<LocalDateTime>exitTime = new AtomicReference<>();

   public ParkingTicket(String ticketId, String spotId, SpotType spotType,
                        String licensePlate, LocalDateTime entryTime)
   {
        this.ticketId = ticketId;
        this.spotId = spotId;
        this.spotType = spotType;
        this.licensePlate = licensePlate;
        this.entryTime = entryTime;
    }

    public boolean markExited(LocalDateTime time)
    {
        return exitTime.compareAndSet(null, time);
    }

    public void setAmount(double amount)
    {
       this.amount = amount;
    }

    public boolean isActive()
    {
        return exitTime.get() == null;
    }

    public String getTicketId()
    {
        return ticketId;
    }
    public String getSpotId()
    {
        return spotId;
    }
    public SpotType getSpotType()
    {
        return spotType;
    }
    public String getLicensePlate()
    {
        return licensePlate;
    }
    public LocalDateTime getEntryTime()
    {
        return entryTime;
    }
    public LocalDateTime getExitTime()
    {
        return exitTime.get();
    }
    public double getAmount()
    {
        return amount;
    }
}
