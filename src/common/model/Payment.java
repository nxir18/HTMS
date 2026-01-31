package common.model;

/**
 * Payment - Represents a payment transaction
 */
public class Payment {
    private String paymentId;
    private String bookingId;
    private double amount;
    private String paymentMethod; // Cash, Card, Online
    private String paymentDate;
    private String status; // Completed, Pending, Failed

    // Constructors
    public Payment() {
    }

    public Payment(String paymentId, String bookingId, double amount, String paymentMethod,
            String paymentDate, String status) {
        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
        this.status = status;
    }

    // Getters and Setters
    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /**
     * Convert payment to file format (pipe-delimited)
     */
    public String toFileFormat() {
        return String.format("%s|%s|%.2f|%s|%s|%s",
                paymentId, bookingId, amount, paymentMethod, paymentDate, status);
    }

    /**
     * Create payment from file format (pipe-delimited)
     */
    public static Payment fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 6) {
            return new Payment(
                    parts[0], // paymentId
                    parts[1], // bookingId
                    Double.parseDouble(parts[2]), // amount
                    parts[3], // paymentMethod
                    parts[4], // paymentDate
                    parts[5] // status
            );
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("Payment %s - Booking: %s | ₱%.2f | %s | %s | %s",
                paymentId, bookingId, amount, paymentMethod, paymentDate, status);
    }
}
