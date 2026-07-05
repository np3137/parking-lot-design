package com.parkinglot.domain.model.payment;

import com.parkinglot.domain.enums.PaymentStatus;
import com.parkinglot.domain.patterns.strategy.payment.PaymentStrategy;

import java.time.LocalDateTime;

public class Payment
{
   private final String paymentId;
   private final String ticketId;
   private final double amount;
   private final LocalDateTime initiatedAt;
   private final PaymentStrategy paymentStrategy;

   private PaymentStatus paymentStatus;

   public Payment(String paymentId, String ticketId, double amount, LocalDateTime initiatedAt,
                  PaymentStrategy paymentStrategy, PaymentStatus paymentStatus)
   {
        this.paymentId = paymentId;
        this.ticketId = ticketId;
        this.amount = amount;
        this.initiatedAt = LocalDateTime.now();
        this.paymentStrategy = paymentStrategy;
        this.paymentStatus = PaymentStatus.PENDING;
   }

    public synchronized boolean markSuccess()
    {
        if (paymentStatus != PaymentStatus.PENDING)
        {
            return false;
        }
        this.paymentStatus = PaymentStatus.SUCCESS;
        return true;
    }

    public synchronized boolean markFailed()
    {
        if (paymentStatus != PaymentStatus.PENDING)
        {
            return false;
        }
        this.paymentStatus = PaymentStatus.FAILED;
        return true;
    }

    public String getPaymentId()
    {
        return paymentId;
    }

    public String getTicketId()
    {
        return ticketId;
    }

    public double getAmount()
    {
        return amount;
    }

    public PaymentStatus getStatus()
    {
        return paymentStatus;
    }

    public LocalDateTime getInitiatedAt()
    {
        return initiatedAt;
    }

    public boolean isSuccess()
    {
        return paymentStatus == PaymentStatus.SUCCESS;
    }
}
