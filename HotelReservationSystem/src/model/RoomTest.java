import model.*; // tumhare domain classes
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoomTest {

    // Normal case: check-in works
    @Test
    void testCheckInRoom() {
        // Arrange
        Room room = new Room(101);
        Guest guest = new Guest(new Name("Ali Khan"), new Address("Karachi"));

        // Act
        room.checkIn(guest);

        // Assert
        assertTrue(room.isOccupied(), "Room should be occupied after check-in");
    }

    // Boundary case: room already occupied
    @Test
    void testCheckInOccupiedRoomThrowsException() {
        // Arrange
        Room room = new Room(101);
        Guest guest1 = new Guest(new Name("Ali Khan"), new Address("Karachi"));
        Guest guest2 = new Guest(new Name("Sara Malik"), new Address("Lahore"));
        room.checkIn(guest1);

        // Act & Assert
        assertThrows(IllegalStateException.class, () -> room.checkIn(guest2));
    }

    // Invalid input: null guest
    @Test
    void testCheckInNullGuestThrowsException() {
        // Arrange
        Room room = new Room(101);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> room.checkIn(null));
    }
}

