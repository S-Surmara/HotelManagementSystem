package org.example;

import org.example.Entity.*;
import org.example.Enums.*;
import org.example.Persistance.*;
import org.example.Service.*;
import org.example.Stratergy.*;

import java.time.LocalDateTime;
import java.util.List;

public class ManagementSystem {

    private final RoomRepositry roomRepository;
    private final BookingRepositry bookingRepository;
    private final BillRepositry billRepository;
    private final CheckInService checkInService;
    private final CheckOutService checkOutService;
    private final PaymentService paymentService;

    public ManagementSystem(PricingStratergy pricingStrategy,
                            PaymentStratergy paymentStrategy) {
        this.roomRepository    = new RoomRepositry();
        this.bookingRepository = new BookingRepositry();
        this.billRepository    = new BillRepositry();
        this.paymentService    = new PaymentService(paymentStrategy, billRepository);
        this.checkInService    = new CheckInService(bookingRepository, paymentService);
        this.checkOutService   = new CheckOutService(pricingStrategy, billRepository, roomRepository);
    }

    // Search available rooms by type
    public List<Room> searchRooms(RoomType type) {
        return roomRepository.getAllRooms(type);
    }

    // Book a room — thread-safe via RoomRepository lock
    public String bookRoom(Guest guest, RoomType type, LocalDateTime checkInTime) {
        Room room = roomRepository.getAvailableRoom(type);
        if (room == null) {
            System.out.println("No available rooms of type: " + type);
            return null;
        }
        checkInService.createBooking(guest, room, checkInTime);
        System.out.println("Room booked: " + room.getRoomId());
        return room.getRoomId();
    }

    // Checkout — generate bill and free room
    public Bill checkOut(String roomId, int pricePerUnit, LocalDateTime checkOutTime) {
        Booking booking = bookingRepository.getBookingByRoomId(roomId);
        if (booking == null) {
            System.out.println("No booking found for room: " + roomId);
            return null;
        }
        Bill bill = checkOutService.generateBill(
                roomId, pricePerUnit, booking.getCheckInTime(), checkOutTime
        );
        System.out.println("Bill generated. Total: " + bill.getTotalAmount());
        return bill;
    }

    // Pay bill
    public void payBill(String billId) {
        paymentService.payBill(billId);
        System.out.println("Payment done for bill: " + billId);
    }

    // Cancel booking
    public void cancelBooking(String roomId) {
        Booking booking = bookingRepository.getBookingByRoomId(roomId);
        if (booking != null) {
            checkInService.cancleBooking(booking);
            roomRepository.getRoom(roomId).setRoomStatus(RoomStatus.AVAILABLE);
            System.out.println("Booking cancelled for room: " + roomId);
        }
    }

    // Add room (staff feature)
    public void addRoom(RoomType type) {
        Room room = new Room(type, RoomStatus.AVAILABLE);
        roomRepository.saveRoom(room);
    }
}

