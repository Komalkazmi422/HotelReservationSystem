package model;

import java.util.ArrayList;
import java.util.List;

public class HotelChain {
    private List<Hotel> hotels = new ArrayList<>();
    private List<Guest> guests = new ArrayList<>();

    public void addHotel(Hotel hotel) {
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel cannot be null");
        }
        
     // Commit 5 placeholder: documentation / assignment logical step
        hotels.add(hotel);
    }

    public void addGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Guest cannot be null");
        }
        guests.add(guest);
    }

    public Reservation makeReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        return reservation;
    }

    public void cancelReservation(Reservation reservation) {
        if (reservation == null) {
            throw new IllegalArgumentException("Reservation cannot be null");
        }
        // logic placeholder
    }

    public void checkInGuest(Room room, Guest guest) {
        room.createGuest(guest);
    }

    public void checkOutGuest(Room room) {
        room.checkout();
    }
}