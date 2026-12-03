package elements;

/**
 * The class for customers at the pizza shop.
 * @author Maryn Wallace
 */
public class Customer {
    private String phoneNumber;
    private String name;
    private String address;
    private String closestLandmark;
    private String accountType;

    public Customer(String phoneNumber, String name, String address, String closestLandmark, String accountType) {
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.address = address;
        this.closestLandmark = closestLandmark;
        this.accountType = accountType;
    }

    /**
     * Returns the phone number of the customer.
     * @return the phone number of the customer.
     */
    public String getPhoneNumber() {
        return phoneNumber;
    }

    /**
     * Returns the name of the customer.
     * @return the name of the customer.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the address of the customer.
     * @return the address of the customer.
     */
    public String getAddress() {
        return address;
    }
}
