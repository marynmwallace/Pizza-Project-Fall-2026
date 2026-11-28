public class Customer {
    private int phoneNumber;
    private String name;
    private String address;
    private String closestLandmark;
    private String accountType;

    public Customer(String name, String address, String closestLandmark, String accountType) {
        this.name = name;
        this.address = address;
        this.closestLandmark = closestLandmark;
        this.accountType = accountType;
    }
}
