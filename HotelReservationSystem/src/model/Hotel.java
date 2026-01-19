package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Hotel {
    private Name name;
    private List<Room> rooms = new ArrayList<>();
    private List<RoomType> roomTypes = new ArrayList<>();

    // Constructor
    public Hotel(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Hotel name cannot be null");
        }
        this.name = name;
    }

    // Add room
    public void addRoom(Room room) {
        if (room == null) throw new IllegalArgumentException("Room cannot be null");
        rooms.add(room);
    }

    // Add room type
    public void addRoomType(RoomType roomType) {
        if (roomType == null) throw new IllegalArgumentException("RoomType cannot be null");
        roomTypes.add(roomType);
    }

    // Check if any room is available
    public boolean available() {
        return rooms.stream().anyMatch(room -> !room.isOccupied());
    }

    // Create reservation
    public Reservation createReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        return reservation;
    }

    // Getters
    public Name getName() { return name; }
    public List<Room> getRooms() { return rooms; }
    public List<RoomType> getRoomTypes() { return roomTypes; }

    // Utility: get available rooms
    public List<Room> getAvailableRooms() {
        return rooms.stream().filter(r -> !r.isOccupied()).collect(Collectors.toList());
    }

    // Utility: find room by number
    public Room findRoomByNumber(int number) {
        for (Room room : rooms) {
            if (room.getNumber() == number) {
                return room;
            }
        }
        return null;
    }
}