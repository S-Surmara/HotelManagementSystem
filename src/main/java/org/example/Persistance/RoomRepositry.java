package org.example.Persistance;

import org.example.Entity.Room;
import org.example.Enums.RoomStatus;
import org.example.Enums.RoomType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;

public class RoomRepositry {


    private final Map<String, Room> roomMap;
    private final ReentrantLock bookingLock = new ReentrantLock();

    public RoomRepositry(){
        this.roomMap = new ConcurrentHashMap<>();
    }

    public void saveRoom(Room room){
        roomMap.put(room.getRoomId(),room);
    }

    public Room getRoom(String roomId){
        return roomMap.get(roomId);
    }

    public Room getAvailableRoom(RoomType type) {
        bookingLock.lock();
        try {
            Room room = roomMap.values().stream()
                    .filter(r -> r.getRoomStatus() == RoomStatus.AVAILABLE
                            && r.getRoomType() == type)
                    .findFirst()
                    .orElse(null);
            if (room != null) {
                room.setRoomStatus(RoomStatus.BOOKED);
            }
            return room;
        } finally {
            bookingLock.unlock();
        }
    }

    public List<Room> getAllRooms(RoomType type){
        bookingLock.lock();
        try {
            List<Room> rooms = roomMap.values().stream()
                    .filter(r -> r.getRoomStatus() == RoomStatus.AVAILABLE
                            && r.getRoomType() == type)
                    .collect(Collectors.toList());
            return rooms;
        } finally {
            bookingLock.unlock();
        }
    }

}
