package mymain;

import model.Address;
import model.Guest;
import model.Hotel;
import model.HotelChain;
import model.Money;
import model.Name;
import model.Reservation;
import model.Room;
import model.RoomKind;
import model.RoomType;

import java.time.LocalDate;

public class MainApp {
    public static void main(String[] args) {

        HotelChain chain = new HotelChain();

        Hotel hotel = new Hotel(new Name("Pearl Continental"));
        chain.addHotel(hotel);

        RoomType deluxe = new RoomType(RoomKind.DOUBLE, new Money(12000));
        hotel.addRoomType(deluxe);

        Room room1 = new Room(101);
        hotel.addRoom(room1);

        Guest guest = Guest.create(new Name("Komal Kazmi"), new Address("Karachi"));
        chain.addGuest(guest);

        Reservation reservation = Reservation.create(
                LocalDate.now(),
                LocalDate.now().plusDays(1),
                LocalDate.now().plusDays(3),
                1
        );

        chain.makeReservation(reservation);
        chain.checkInGuest(room1, guest);

        System.out.println("Guest checked in: " + guest.getName().getValue());
        System.out.println("Room occupied? " + room1.isOccupied());

        chain.checkOutGuest(room1);
        System.out.println("After checkout, room occupied? " + room1.isOccupied());
    }
}