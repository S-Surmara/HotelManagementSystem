package org.example.Service;

import org.example.Entity.Bill;
import org.example.Enums.RoomStatus;
import org.example.Persistance.BillRepositry;
import org.example.Persistance.RoomRepositry;
import org.example.Stratergy.PaymentStratergy;
import org.example.Stratergy.PricingStratergy;

import java.time.LocalDateTime;

public class CheckOutService {
    BillRepositry billRepositry;
    PricingStratergy pricingStratergy;

    RoomRepositry roomRepositry;

    public CheckOutService(PricingStratergy pricingStratergy,BillRepositry billRepositry,RoomRepositry roomRepositry){
        this.pricingStratergy = pricingStratergy;
        this.billRepositry = billRepositry;
        this.roomRepositry = roomRepositry;
    }
    public Bill generateBill(String roomId,int dynamicPrice, LocalDateTime checkInTime,LocalDateTime checkOutTime){
        double amount = pricingStratergy.calculatePrice(dynamicPrice,checkInTime,checkOutTime);
        double tax = 0.18*amount;
        double totalAmount = amount + tax;
        Bill bill = new Bill(roomId,amount,tax,totalAmount);
        billRepositry.saveBill(bill);
        roomRepositry.getRoom(roomId).setRoomStatus(RoomStatus.AVAILABLE);
        return bill;
    }
}
