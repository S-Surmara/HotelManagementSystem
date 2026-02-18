package org.example.Persistance;

import org.example.Entity.Bill;

import java.util.HashMap;
import java.util.Map;

public class BillRepositry {
    Map<String,Bill> billMap;
    Map<String,Bill> roomBillMap;
    public BillRepositry(){
        this.billMap = new HashMap<>();
        this.roomBillMap = new HashMap<>();
    }

    public void saveBill(Bill bill){
        billMap.put(bill.getBillId(),bill);
        roomBillMap.put(bill.getRoomId(),bill);
    }


    public double getBillAmount(String billId){
        return billMap.get(billId).getTotalAmount();
    }

    public Bill getBillByRoom(String roomId){
        return roomBillMap.get(roomId);
    }
}
