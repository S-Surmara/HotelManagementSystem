package org.example.Stratergy;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyPricingStratergy implements PricingStratergy{
    @Override
    public double calculatePrice(int perHourPrice,LocalDateTime checkInTime, LocalDateTime checkOutTime){
        Duration stay = Duration.between(checkInTime, checkOutTime);
        double hours = stay.toHours();
        double extraMins = stay.toMinutes() % 60;
        double billableHours = extraMins > 0 ? hours + 1 : hours;
        return (billableHours*perHourPrice);
    }
}
