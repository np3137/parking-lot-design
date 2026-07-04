package com.parkinglot.domain.patterns.strategy.payment;

public class CreditCardPaymentStrategy implements PaymentStrategy
{
    @Override
    public boolean pay(double amount)
    {
        System.out.println("Charged $" + amount + " to Credit Card");
        return true;
    }
}
