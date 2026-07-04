package com.parkinglot.domain.patterns.strategy.payment;

public interface PaymentStrategy
{
    boolean pay(double amount);
}
