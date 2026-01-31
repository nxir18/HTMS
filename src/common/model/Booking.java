package common.model;

/**
 * Booking - Represents a hotel room booking
 */
public class Booking {
    private String bookingId;
    private String customerId;
    private String roomId;
    private String checkInDate;
    private String checkOutDate;
    private int numberOfNights;
    private double totalAmount;
    private String bookingStatus; // Confirmed, Cancelled, Completed
    private String bookingDate;
    private boolean isPaid;

    // Constructors
    public Booking() {
    }

    public Booking(String bookingId, String customerId, String roomId, String checkInDate,
            String checkOutDate, int numberOfNights, double totalAmount,
            String bookingStatus, String bookingDate, boolean isPaid) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfNights = numberOfNights;
        this.totalAmount = totalAmount;
        this.bookingStatus = bookingStatus;
        this.bookingDate = bookingDate;
        this.isPaid = isPaid;
    }

    // Getters and Setters
    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(String checkInDate) {
        this.checkInDate = checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(String checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public int getNumberOfNights() {
        return numberOfNights;
    }

    public void setNumberOfNights(int numberOfNights) {
        this.numberOfNights = numberOfNights;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    /**
     * Convert booking to file format (pipe-delimited)
     */
    public String toFileFormat() {
        return String.format("%s|%s|%s|%s|%s|%d|%.2f|%s|%s|%b",
                bookingId, customerId, roomId, checkInDate, checkOutDate,
                numberOfNights, totalAmount, bookingStatus, bookingDate, isPaid);
    }

    /**
     * Create booking from file format (pipe-delimited)
     */
    public static Booking fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 10) {
            return new Booking(
                    parts[0], // bookingId
                    parts[1], // customerId
                    parts[2], // roomId
                    parts[3], // checkInDate
                    parts[4], // checkOutDate
                    Integer.parseInt(parts[5]), // numberOfNights
                    Double.parseDouble(parts[6]), // totalAmount
                    parts[7], // bookingStatus
                    parts[8], // bookingDate
                    Boolean.parseBoolean(parts[9]) // isPaid
            );
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("Booking %s - Customer: %s | Room: %s | %s to %s (%d nights) | ₱%.2f | %s | %s",
                bookingId, customerId, roomId, checkInDate, checkOutDate, numberOfNights,
                totalAmount, bookingStatus, isPaid ? "Paid" : "Unpaid");
    }
}
