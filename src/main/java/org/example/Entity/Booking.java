package org.example.Entity;

import org.example.Enums.BookingStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class Booking {

    BookingStatus bookingStatus;
    String bookingId;
    String guestId;
    String roomId;
    LocalDateTime checkInTime;

    public Booking(BookingStatus bookingStatus,String guestId,String roomId,LocalDateTime checkInTime){
        this.bookingId = UUID.randomUUID().toString();
        this.bookingStatus = bookingStatus;
        this.guestId = guestId;
        this.roomId = roomId;
        this.checkInTime = checkInTime;
    }

    public BookingStatus getBookingStatus() {
        return bookingStatus;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getGuestId() {
        return guestId;
    }

    public String getRoomId() {
        return roomId;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setBookingStatus(BookingStatus bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}
