package org.example.Stratergy;

import java.time.LocalDateTime;

public interface PricingStratergy {
    double calculatePrice(int dynamicPrice,LocalDateTime checkInTime,LocalDateTime checkOutTime);
}
