package guest.service;

import common.model.Room;
import common.model.Customer;
import common.model.Booking;
import common.model.Payment;
import common.filehandler.TransactionFileHandler;
import common.utils.UIHelper;
import common.utils.DateHelper;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * GuestBookingService - Business logic for guest operations
 */
public class GuestBookingService {

    private String currentCustomerId;

    public GuestBookingService() {
    }

    public void setCurrentCustomerId(String customerId) {
        this.currentCustomerId = customerId;
    }

    public String getCurrentCustomerId() {
        return currentCustomerId;
    }

    // ==================== CUSTOMER REGISTRATION ====================

    /**
     * Register a new customer
     */
    public String registerCustomer(String name, String email, String phoneNumber, String address) {
        String customerId = TransactionFileHandler.generateCustomerId();
        String registrationDate = DateHelper.getCurrentDateString();

        Customer customer = new Customer(customerId, name, email, phoneNumber, address, registrationDate);
        TransactionFileHandler.addCustomer(customer);

        UIHelper.printSuccess("Registration successful! Your Customer ID is: " + customerId);
        return customerId;
    }

    /**
     * Find customer by ID
     */
    public Customer getCustomerById(String customerId) {
        return TransactionFileHandler.findCustomerById(customerId);
    }

    // ==================== ROOM SEARCH & BROWSING ====================

    /**
     * View all available rooms
     */
    public void viewAvailableRooms() {
        List<Room> rooms = TransactionFileHandler.loadRooms();
        List<Room> availableRooms = rooms.stream()
                .filter(Room::isAvailable)
                .collect(Collectors.toList());

        if (availableRooms.isEmpty()) {
            UIHelper.printWarning("No rooms available at the moment.");
            return;
        }

        UIHelper.printHeader("EXCLUSIVELY AVAILABLE SUITES");

        for (Room room : availableRooms) {
            displayRoomCard(room);
        }

        UIHelper.printInfo("Total available rooms: " + availableRooms.size());
    }

    /**
     * Search rooms by type
     */
    public void searchRoomsByType(String roomType) {
        List<Room> rooms = TransactionFileHandler.loadRooms();
        List<Room> matchingRooms = rooms.stream()
                .filter(Room::isAvailable)
                .filter(r -> r.getRoomType().equalsIgnoreCase(roomType))
                .collect(Collectors.toList());

        if (matchingRooms.isEmpty()) {
            UIHelper.printWarning("No " + roomType + " rooms available.");
            return;
        }

        UIHelper.printHeader(roomType.toUpperCase() + " ROOMS");

        for (Room room : matchingRooms) {
            displayRoomCard(room);
        }

        UIHelper.printInfo("Found " + matchingRooms.size() + " " + roomType + " room(s)");
    }

    /**
     * Search rooms by price range
     */
    public void searchRoomsByPriceRange(double minPrice, double maxPrice) {
        List<Room> rooms = TransactionFileHandler.loadRooms();
        List<Room> matchingRooms = rooms.stream()
                .filter(Room::isAvailable)
                .filter(r -> r.getPricePerNight() >= minPrice && r.getPricePerNight() <= maxPrice)
                .collect(Collectors.toList());

        if (matchingRooms.isEmpty()) {
            UIHelper.printWarning("No rooms found in price range ₱" + minPrice + " - ₱" + maxPrice);
            return;
        }

        UIHelper.printHeader("ROOMS IN PRICE RANGE ₱" + minPrice + " - ₱" + maxPrice);

        for (Room room : matchingRooms) {
            displayRoomCard(room);
        }

        UIHelper.printInfo("Found " + matchingRooms.size() + " room(s)");
    }

    /**
     * Display a suite as a luxury VIP card
     */
    private void displayRoomCard(Room room) {
        // Determine if VIP based on price and type
        boolean isVIP = room.getPricePerNight() >= 4500 ||
                room.getRoomType().equalsIgnoreCase("Deluxe") ||
                room.getRoomType().toLowerCase().contains("presidential");

        UIHelper.printVIPRoomCard(
                room.getRoomNumber(),
                room.getRoomType(),
                room.getPricePerNight(),
                room.getFloor(),
                room.getMaxOccupancy(),
                room.getAmenities(),
                room.getRoomId(),
                isVIP);
    }

    // ==================== BOOKING OPERATIONS ====================

    /**
     * Create a new booking
     */
    public String createBooking(String customerId, String roomId, String checkInDate, String checkOutDate) {
        // Validate room exists and is available
        Room room = TransactionFileHandler.findRoomById(roomId);
        if (room == null) {
            UIHelper.printError("Room not found!");
            return null;
        }

        if (!room.isAvailable()) {
            UIHelper.printError("Room is not available!");
            return null;
        }

        // Validate dates
        try {
            LocalDate checkIn = DateHelper.parseDate(checkInDate);
            LocalDate checkOut = DateHelper.parseDate(checkOutDate);

            if (!DateHelper.isValidFutureDate(checkIn)) {
                UIHelper.printError("Check-in date must be today or in the future!");
                return null;
            }

            if (!DateHelper.isValidDateRange(checkIn, checkOut)) {
                UIHelper.printError("Check-out date must be after check-in date!");
                return null;
            }

            // Calculate booking details
            long numberOfNights = DateHelper.daysBetween(checkIn, checkOut);
            double totalAmount = numberOfNights * room.getPricePerNight();

            // Create booking
            String bookingId = TransactionFileHandler.generateBookingId();
            String bookingDate = DateHelper.getCurrentDateString();

            Booking booking = new Booking(
                    bookingId, customerId, roomId, checkInDate, checkOutDate,
                    (int) numberOfNights, totalAmount, "Confirmed", bookingDate, false);

            // Save booking
            TransactionFileHandler.addBooking(booking);

            // Update room availability
            room.setAvailable(false);
            TransactionFileHandler.updateRoom(room);

            // Display booking summary
            displayBookingSummary(booking, room);

            UIHelper.printSuccess("Booking created successfully! Booking ID: " + bookingId);
            return bookingId;

        } catch (Exception e) {
            UIHelper.printError("Invalid date format! Please use yyyy-MM-dd format.");
            return null;
        }
    }

    /**
     * Display booking summary
     */
    private void displayBookingSummary(Booking booking, Room room) {
        UIHelper.printHeader("BOOKING SUMMARY");
        System.out.println("  " + UIHelper.BOLD_CYAN + "Booking ID:      " + UIHelper.RESET + booking.getBookingId());
        System.out.println("  " + UIHelper.BOLD_CYAN + "Room:            " + UIHelper.RESET + room.getRoomNumber()
                + " (" + room.getRoomType() + ")");
        System.out.println("  " + UIHelper.BOLD_CYAN + "Check-In:        " + UIHelper.RESET + booking.getCheckInDate());
        System.out
                .println("  " + UIHelper.BOLD_CYAN + "Check-Out:       " + UIHelper.RESET + booking.getCheckOutDate());
        System.out.println(
                "  " + UIHelper.BOLD_CYAN + "Number of Nights:" + UIHelper.RESET + " " + booking.getNumberOfNights());
        System.out.println("  " + UIHelper.BOLD_CYAN + "Price per Night: " + UIHelper.RESET
                + String.format("₱%.2f", room.getPricePerNight()));
        System.out.println("  " + UIHelper.BOLD_GREEN + "Total Amount:    " + UIHelper.RESET
                + String.format("₱%.2f", booking.getTotalAmount()));
        System.out.println(
                "  " + UIHelper.BOLD_YELLOW + "Status:          " + UIHelper.RESET + booking.getBookingStatus());
        System.out.println();
    }

    /**
     * View customer's bookings
     */
    public void viewMyBookings(String customerId) {
        List<Booking> allBookings = TransactionFileHandler.loadBookings();
        List<Booking> myBookings = allBookings.stream()
                .filter(b -> b.getCustomerId().equals(customerId))
                .collect(Collectors.toList());

        if (myBookings.isEmpty()) {
            UIHelper.printWarning("You have no bookings.");
            return;
        }

        UIHelper.printHeader("MY BOOKINGS");
        UIHelper.printTableHeader("Booking ID", "Room", "Check-In", "Status", "Amount");

        for (Booking booking : myBookings) {
            Room room = TransactionFileHandler.findRoomById(booking.getRoomId());
            UIHelper.printTableRow(
                    booking.getBookingId(),
                    room != null ? room.getRoomNumber() : booking.getRoomId(),
                    booking.getCheckInDate(),
                    booking.getBookingStatus(),
                    String.format("₱%.2f", booking.getTotalAmount()));
        }

        UIHelper.printTableFooter(5);
        UIHelper.printInfo("Total bookings: " + myBookings.size());
    }

    /**
     * Cancel a booking
     */
    public boolean cancelBooking(String bookingId, String customerId) {
        Booking booking = TransactionFileHandler.findBookingById(bookingId);

        if (booking == null) {
            UIHelper.printError("Booking not found!");
            return false;
        }

        if (!booking.getCustomerId().equals(customerId)) {
            UIHelper.printError("This booking does not belong to you!");
            return false;
        }

        if (!booking.getBookingStatus().equals("Confirmed")) {
            UIHelper.printError("Booking is already " + booking.getBookingStatus());
            return false;
        }

        // Update booking status
        booking.setBookingStatus("Cancelled");
        TransactionFileHandler.updateBooking(booking);

        // Make room available again
        Room room = TransactionFileHandler.findRoomById(booking.getRoomId());
        if (room != null) {
            room.setAvailable(true);
            TransactionFileHandler.updateRoom(room);
        }

        UIHelper.printSuccess("Booking cancelled successfully!");
        return true;
    }

    // ==================== PAYMENT OPERATIONS ====================

    /**
     * Make a payment
     */
    public String makePayment(String bookingId, String customerId, String paymentMethod) {
        Booking booking = TransactionFileHandler.findBookingById(bookingId);

        if (booking == null) {
            UIHelper.printError("Booking not found!");
            return null;
        }

        if (!booking.getCustomerId().equals(customerId)) {
            UIHelper.printError("This booking does not belong to you!");
            return null;
        }

        if (booking.isPaid()) {
            UIHelper.printWarning("This booking is already paid!");
            return null;
        }

        // Create payment
        String paymentId = TransactionFileHandler.generatePaymentId();
        String paymentDate = DateHelper.getCurrentDateString();

        Payment payment = new Payment(
                paymentId, bookingId, booking.getTotalAmount(),
                paymentMethod, paymentDate, "Completed");

        TransactionFileHandler.addPayment(payment);

        // Update booking as paid
        booking.setPaid(true);
        TransactionFileHandler.updateBooking(booking);

        // Display receipt
        displayPaymentReceipt(payment, booking);

        UIHelper.printSuccess("Payment completed successfully! Payment ID: " + paymentId);
        return paymentId;
    }

    /**
     * Display payment receipt
     */
    private void displayPaymentReceipt(Payment payment, Booking booking) {
        Room room = TransactionFileHandler.findRoomById(booking.getRoomId());
        Customer customer = TransactionFileHandler.findCustomerById(booking.getCustomerId());

        UIHelper.printHeader("PAYMENT RECEIPT");
        System.out.println("  " + UIHelper.BOLD_CYAN + "Payment ID:      " + UIHelper.RESET + payment.getPaymentId());
        System.out.println("  " + UIHelper.BOLD_CYAN + "Booking ID:      " + UIHelper.RESET + booking.getBookingId());
        System.out.println("  " + UIHelper.BOLD_CYAN + "Customer:        " + UIHelper.RESET
                + (customer != null ? customer.getName() : booking.getCustomerId()));
        System.out.println("  " + UIHelper.BOLD_CYAN + "Room:            " + UIHelper.RESET
                + (room != null ? room.getRoomNumber() : booking.getRoomId()));
        System.out.println("  " + UIHelper.BOLD_CYAN + "Check-In:        " + UIHelper.RESET + booking.getCheckInDate());
        System.out
                .println("  " + UIHelper.BOLD_CYAN + "Check-Out:       " + UIHelper.RESET + booking.getCheckOutDate());
        System.out.println(
                "  " + UIHelper.BOLD_CYAN + "Nights:          " + UIHelper.RESET + booking.getNumberOfNights());
        System.out.println("  " + UIHelper.BOLD_GREEN + "Amount Paid:     " + UIHelper.RESET
                + String.format("₱%.2f", payment.getAmount()));
        System.out
                .println("  " + UIHelper.BOLD_CYAN + "Payment Method:  " + UIHelper.RESET + payment.getPaymentMethod());
        System.out.println("  " + UIHelper.BOLD_CYAN + "Payment Date:    " + UIHelper.RESET + payment.getPaymentDate());
        System.out.println("  " + UIHelper.BOLD_GREEN + "Status:          " + UIHelper.RESET + payment.getStatus());
        System.out.println();
        UIHelper.printInfo("Thank you for your payment!");
    }
}
