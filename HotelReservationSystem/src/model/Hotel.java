package model;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private Name name;
    private List<Room> rooms = new ArrayList<>();
    private List<RoomType> roomTypes = new ArrayList<>();

    public Hotel(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Hotel name cannot be null");
        }
        this.name = name;
    }

    public void addRoom(Room room) {
        if (room == null) throw new IllegalArgumentException("Room cannot be null");
        rooms.add(room);
    }

    public void addRoomType(RoomType roomType) {
        if (roomType == null) throw new IllegalArgumentException("RoomType cannot be null");
        roomTypes.add(roomType);
    }

    public boolean available() {
        return rooms.stream().anyMatch(room -> !room.isOccupied());
    }

    public Reservation createReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        return reservation;
    }
}