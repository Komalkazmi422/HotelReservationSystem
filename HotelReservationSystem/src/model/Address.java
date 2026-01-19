package model;

public class Address {
    private String details;

    public Address(String details) {
        if (details == null || details.isBlank()) {
            throw new IllegalArgumentException("Address cannot be empty");
        }
        this.details = details;
    }

    public String getDetails() {
        return details;
    }
}

