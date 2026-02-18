package org.example.Entity;

import java.util.UUID;

public class Bill {
    String billId;
    String roomId;
    double amount;
    double tax;
    double totalAmount;

    public Bill(String roomId,double amount,double tax,double totalAmount){
        this.billId = UUID.randomUUID().toString();
        this.roomId = roomId;
        this.amount = amount;
        this.tax = tax;
        this.totalAmount = totalAmount;
    }

    public String getBillId() {
        return billId;
    }

    public double getAmount() {
        return amount;
    }

    public double getTax() {
        return tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getRoomId() { return this.roomId; }
}
