package org.example.Stratergy;

import java.time.Duration;
import java.time.LocalDateTime;

public class FixedPricingStratergy implements PricingStratergy{
    @Override
    public double calculatePrice(int fixedPrice,LocalDateTime checkInTime, LocalDateTime checkOutTime){
        Duration stay = Duration.between(checkInTime, checkOutTime);
        double days = stay.toDays();
        double hours = stay.toHours() % 24;
        double billableDays = hours > 0 ? days + 1 : days;
        return (billableDays*fixedPrice);
    }
}
