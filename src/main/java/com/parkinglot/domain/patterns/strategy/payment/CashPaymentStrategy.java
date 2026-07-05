package com.parkinglot.domain.patterns.strategy.payment;

public class CashPaymentStrategy implements PaymentStrategy
{
    @Override
    public boolean pay(double amount)
    {
        System.out.println("Collected $" + amount + " in Cash");
        return true;
    }
}
