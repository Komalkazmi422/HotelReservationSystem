package model;

public class Room {
    private int number;
    private Guest occupant;

    public Room(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
        this.number = number;
    }

    public boolean isOccupied() {
        return occupant != null;
    }

    public void createGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Guest cannot be null");
        }
        if (isOccupied()) {
            throw new IllegalStateException("Room already occupied");
        }
        this.occupant = guest;
    }

    public void checkout() {
        this.occupant = null;
    }
}
//Commit placeholder: logical progress, no code changes