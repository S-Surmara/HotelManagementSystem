package org.example.Persistance;

import org.example.Entity.Room;
import org.example.Enums.RoomStatus;
import org.example.Enums.RoomType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RoomRepositry {
    Map<String, Room> roomMap;
    public RoomRepositry(){
        this.roomMap = new HashMap<>();
    }

    public void saveRoom(Room room){
        roomMap.put(room.getRoomId(),room);
    }

    public Room getRoom(String roomId){
        return roomMap.get(roomId);
    }

    public List<Room> getAllRooms(){
        return new ArrayList<>(roomMap.values());
    }

    public List<Room> getAvailableRooms(RoomType type) {
        return roomMap.values().stream()
                .filter(room -> room.getRoomStatus() == RoomStatus.AVAILABLE)
                .filter(room -> room.getRoomType() == type)
                .collect(Collectors.toList());
    }

}
