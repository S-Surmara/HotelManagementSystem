package org.example.Persistance;

import org.example.Entity.Booking;

import java.util.HashMap;
import java.util.Map;

public class BookingRepositry {
    Map<String, Booking> bookingMap;
    Map<String,Booking> roomBookingMap;
    public BookingRepositry(){
        this.bookingMap = new HashMap<>();
        this.roomBookingMap = new HashMap<>(); 
    }

    public void saveBooking(Booking booking){
        bookingMap.put(booking.getBookingId(),booking);
        roomBookingMap.put(booking.getRoomId(),booking);
    }

    public Booking getBooking(String bookingId){
        return bookingMap.get(bookingId);
    }

    public Booking getBookingByRoomId(String roomId) {return roomBookingMap.get(roomId);}

}
