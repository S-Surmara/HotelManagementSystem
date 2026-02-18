package org.example.Service;

import org.example.Entity.Booking;
import org.example.Entity.Guest;
import org.example.Entity.Room;
import org.example.Enums.BookingStatus;
import org.example.Enums.RoomStatus;
import org.example.Persistance.BookingRepositry;

import java.time.LocalDateTime;

public class CheckInService {
    BookingRepositry bookingRepositry;
    PaymentService paymentService;

    public CheckInService(BookingRepositry bookingRepositry, PaymentService paymentService) {
        this.bookingRepositry = bookingRepositry;
        this.paymentService = paymentService;
    }

    public void createBooking(Guest guest, Room room, LocalDateTime checkInTime){
        Booking booking = new Booking(BookingStatus.BOOKED,guest.getId(),room.getRoomId(),checkInTime);
        bookingRepositry.saveBooking(booking);
        room.setRoomStatus(RoomStatus.BOOKED);
    }

    public void cancleBooking(Booking booking){
        booking.setBookingStatus(BookingStatus.CANCELLED);
        paymentService.refundAmount(booking);
    }
}
