package org.example.Entity;

import org.example.Enums.RoomStatus;
import org.example.Enums.RoomType;

import java.util.UUID;

public class Room {

    String roomId;
    RoomType roomType;
    RoomStatus roomStatus;

    public Room(RoomType roomType, RoomStatus roomStatus) {
        this.roomId = UUID.randomUUID().toString();
        this.roomType = roomType;
        this.roomStatus = roomStatus;
    }

    public String getRoomId() {
        return roomId;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public RoomStatus getRoomStatus() {
        return roomStatus;
    }

    public void setRoomStatus(RoomStatus roomStatus) {
        this.roomStatus = roomStatus;
    }
}
