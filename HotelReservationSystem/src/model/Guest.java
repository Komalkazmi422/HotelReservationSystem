package model;

public class Guest {
    private Name name;
    private Address addressDetails;

    public Guest(Name name, Address addressDetails) {
        if (name == null || addressDetails == null) {
            throw new IllegalArgumentException("Guest details cannot be null");
        }
        this.name = name;
        this.addressDetails = addressDetails;
    }

    public static Guest create(Name name, Address addressDetails) {
        return new Guest(name, addressDetails);
    }

    public Name getName() {
        return name;
    }
}