package org.example;

import org.example.Entity.Bill;
import org.example.Entity.Guest;
import org.example.Enums.RoomType;
import org.example.Stratergy.CreditCardPayment;
import org.example.Stratergy.FixedPricingStratergy;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Setup system with FixedPricing + CreditCard payment
        ManagementSystem hotel = new ManagementSystem(
                new FixedPricingStratergy(),
                new CreditCardPayment()
        );

        // Staff adds rooms
        hotel.addRoom(RoomType.SINGLE);
        hotel.addRoom(RoomType.DOUBLE);
        hotel.addRoom(RoomType.SUITE);

        // Guest checks in
        Guest guest1 = new Guest("Aryan", "GOVT1234");
        LocalDateTime checkIn  = LocalDateTime.of(2026, 2, 18, 12, 0);
        LocalDateTime checkOut = LocalDateTime.of(2026, 2, 20, 11, 0);

        String roomId = hotel.bookRoom(guest1, RoomType.SINGLE, checkIn);

        if (roomId != null) {
            // Guest checks out — ₹2000/day fixed price
            Bill bill = hotel.checkOut(roomId, 2000, checkOut);

            if (bill != null) {
                System.out.println("Amount   : " + bill.getAmount());
                System.out.println("Tax (18%): " + bill.getTax());
                System.out.println("Total    : " + bill.getTotalAmount());

                // Pay the bill
                hotel.payBill(bill.getBillId());
            }
        }

        // Concurrent booking test
        Guest guest2 = new Guest("Priya", "GOVT5678");
        Guest guest3 = new Guest("Raj",   "GOVT9999");

        Thread t1 = new Thread(() -> hotel.bookRoom(guest2, RoomType.DOUBLE, checkIn));
        Thread t2 = new Thread(() -> hotel.bookRoom(guest3, RoomType.DOUBLE, checkIn));
        t1.start();
        t2.start();
    }
}