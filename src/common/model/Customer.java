package common.model;

/**
 * Customer - Represents a hotel customer (unified for admin and guest)
 */
public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private String registrationDate;

    // Constructors
    public Customer() {
    }

    public Customer(String customerId, String name, String email, String phoneNumber,
            String address, String registrationDate) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.registrationDate = registrationDate;
    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(String registrationDate) {
        this.registrationDate = registrationDate;
    }

    /**
     * Convert customer to file format (pipe-delimited)
     */
    public String toFileFormat() {
        return String.format("%s|%s|%s|%s|%s|%s",
                customerId, name, email, phoneNumber, address, registrationDate);
    }

    /**
     * Create customer from file format (pipe-delimited)
     */
    public static Customer fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 6) {
            return new Customer(
                    parts[0], // customerId
                    parts[1], // name
                    parts[2], // email
                    parts[3], // phoneNumber
                    parts[4], // address
                    parts[5] // registrationDate
            );
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("Customer %s - %s | %s | %s | Registered: %s",
                customerId, name, email, phoneNumber, registrationDate);
    }
}
