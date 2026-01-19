package model;

public class Room {
    private int number;
    private Guest occupant;
    private RoomType type; // New attribute
    private double price;  // New attribute

    // Constructor
    public Room(int number, RoomType type, double price) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
        if (type == null) {
            throw new IllegalArgumentException("RoomType cannot be null");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        this.number = number;
        this.type = type;
        this.price = price;
        this.occupant = null;
    }

    // Check if room is occupied
    public boolean isOccupied() {
        return occupant != null;
    }

    // Assign guest to room
    public void createGuest(Guest guest) {
        if (guest == null) {
            throw new IllegalArgumentException("Guest cannot be null");
        }
        if (isOccupied()) {
            throw new IllegalStateException("Room already occupied");
        }
        this.occupant = guest;
    }

    // Checkout guest
    public void checkout() {
        this.occupant = null;
    }

    // Getters
    public int getNumber() { return number; }
    public Guest getOccupant() { return occupant; }
    public RoomType getType() { return type; }
    public double getPrice() { return price; }
}