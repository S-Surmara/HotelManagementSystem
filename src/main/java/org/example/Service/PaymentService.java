package org.example.Service;

import org.example.Entity.Bill;
import org.example.Entity.Booking;
import org.example.Persistance.BillRepositry;
import org.example.Persistance.BookingRepositry;
import org.example.Stratergy.PaymentStratergy;

public class PaymentService {
    PaymentStratergy paymentStratergy;
    BillRepositry billRepositry;

    public PaymentService(PaymentStratergy paymentStratergy, BillRepositry billRepositry){
        this.paymentStratergy = paymentStratergy;
        this.billRepositry = billRepositry;
    }

    public void payBill(String billId){
        double amount = billRepositry.getBillAmount(billId);
        paymentStratergy.pay(amount);
    }

    public void refundAmount(Booking booking){
        double amount = (billRepositry.getBillByRoom(booking.getRoomId())).getTotalAmount();
        paymentStratergy.refund(amount);
    }
}
