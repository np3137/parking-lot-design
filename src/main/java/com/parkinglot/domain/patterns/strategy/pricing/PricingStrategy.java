package com.parkinglot.domain.patterns.strategy.pricing;

import com.parkinglot.domain.enums.SpotType;
import java.time.LocalDateTime;

public interface PricingStrategy
{
   double calculatePrice(LocalDateTime entry, LocalDateTime exit, SpotType spotType);
}
