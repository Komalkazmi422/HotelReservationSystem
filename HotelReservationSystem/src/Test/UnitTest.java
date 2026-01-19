package Test;

import model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class UnitTest {

    // ---------------- GUEST TESTS ----------------
    @Test
    void testGuestCreation_Normal() {
        // Arrange
        Name name = new Name("Ali");
        Address address = new Address("Lahore");

        // Act
        Guest guest = Guest.create(name, address);

        // Assert
        assertNotNull(guest);
        assertEquals("Ali", guest.getName().getValue());
    }

    @Test
    void testGuestCreation_InvalidName() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> new Name(""));
    }

    // ---------------- ROOM TESTS ----------------
    @Test
    void testRoomOccupancy_Normal() {
        // Arrange
        Room room = new Room(101);
        Guest guest = Guest.create(new Name("Sara"), new Address("Islamabad"));

        // Act
        room.createGuest(guest);

        // Assert
        assertTrue(room.isOccupied());
    }

    @Test
    void testRoomCheckout() {
        // Arrange
        Room room = new Room(102);
        Guest guest = Guest.create(new Name("Hina"), new Address("Karachi"));
        room.createGuest(guest);

        // Act
        room.checkout();

        // Assert
        assertFalse(room.isOccupied());
    }

    @Test
    void testRoomInvalidNumber() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Room(0));
    }

    // ---------------- ROOM TYPE TESTS ----------------
    @Test
    void testRoomTypeCreation() {
        // Arrange
        RoomType roomType = new RoomType(RoomKind.DOUBLE, new Money(10000));

        // Act & Assert
        assertEquals(RoomKind.DOUBLE, roomType.getKind());
        assertEquals(10000, roomType.getCost().getAmount());
    }

    @Test
    void testRoomTypeInvalidCost() {
        // Arrange & Act & Assert
        assertThrows(IllegalArgumentException.class, () -> new Money(-500));
    }

    // ---------------- RESERVATION TESTS ----------------
    @Test
    void testReservationCreation_Normal() {
        // Arrange
        LocalDate today = LocalDate.now();

        // Act
        Reservation reservation = Reservation.create(
                today,
                today.plusDays(1),
                today.plusDays(3),
                1
        );

        // Assert
        assertEquals(1, reservation.getNumber());
    }

    @Test
    void testReservationInvalidDates() {
        // Arrange
        LocalDate today = LocalDate.now();

        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> Reservation.create(today, today.plusDays(5), today.plusDays(2), 2));
    }

    // ---------------- HOTEL TESTS ----------------
    @Test
    void testHotelAvailability() {
        // Arrange
        Hotel hotel = new Hotel(new Name("Avari"));
        hotel.addRoom(new Room(201));

        // Act
        boolean available = hotel.available();

        // Assert
        assertTrue(available);
    }

    // ---------------- HOTEL CHAIN TESTS ----------------
    @Test
    void testCheckInAndCheckOut() {
        // Arrange
        HotelChain chain = new HotelChain();
        Hotel hotel = new Hotel(new Name("PC"));
        chain.addHotel(hotel);

        Room room = new Room(301);
        hotel.addRoom(room);

        Guest guest = Guest.create(new Name("Komal"), new Address("Karachi"));
        chain.addGuest(guest);

        // Act
        chain.checkInGuest(room, guest);
        boolean occupiedAfterCheckIn = room.isOccupied();

        chain.checkOutGuest(room);
        boolean occupiedAfterCheckOut = room.isOccupied();

        // Assert
        assertTrue(occupiedAfterCheckIn);
        assertFalse(occupiedAfterCheckOut);
    }
}
//Commit placeholder: logical progress, no code changes