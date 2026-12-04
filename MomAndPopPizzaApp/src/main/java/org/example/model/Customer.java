package org.example.model;

// Represents a customer record loaded from the checkout database.
public class Customer {
    private final String phoneNumber;
    private final String name;
    private final String address;
    private final String closestLandmark;
    private final String accountType;

    public Customer(String phoneNumber, String name, String address,
                    String closestLandmark, String accountType) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.address = address;
        this.closestLandmark = closestLandmark;
        this.accountType = accountType;
    }

    public String getPhoneNumber() { return phoneNumber; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getClosestLandmark() { return closestLandmark; }
    public String getAccountType() { return accountType; }
}
