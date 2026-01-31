package guest.ui;

import guest.service.GuestBookingService;
import common.model.Customer;
import common.utils.UIHelper;

/**
 * GuestMenu - Guest user interface
 */
public class GuestMenu {

    private GuestBookingService bookingService;
    private String currentCustomerId;

    public GuestMenu() {
        this.bookingService = new GuestBookingService();
    }

    /**
     * Display main guest menu
     */
    public void displayMenu() {
        // Check if customer is registered
        if (currentCustomerId == null) {
            if (!customerLoginOrRegister()) {
                return; // User chose to go back
            }
        }

        // Main guest menu loop
        while (true) {
            UIHelper.clearScreen();
            Customer customer = bookingService.getCustomerById(currentCustomerId);
            String customerName = customer != null ? customer.getName() : "Guest";

            UIHelper.printHeader("GUEST PORTAL - Welcome, " + customerName + "!");

            UIHelper.printSectionHeader(" 🛏  BROWSE ROOMS ");
            UIHelper.printMenuItemWithIcon("1", "View All Available Rooms", "🏨");
            UIHelper.printMenuItemWithIcon("2", "Search by Room Type", "🔍");
            UIHelper.printMenuItemWithIcon("3", "Search by Price Range", "💰");

            UIHelper.printSectionHeader(" 📅 BOOKINGS ");
            UIHelper.printMenuItemWithIcon("4", "Make a Booking", "➕");
            UIHelper.printMenuItemWithIcon("5", "View My Bookings", "📋");
            UIHelper.printMenuItemWithIcon("6", "Cancel a Booking", "❌");

            UIHelper.printSectionHeader(" 💳 PAYMENT ");
            UIHelper.printMenuItemWithIcon("7", "Make a  Payment", "💵");

            UIHelper.printSectionHeader(" 👤 ACCOUNT ");
            UIHelper.printMenuItemWithIcon("0", "Logout", "🚪");

            System.out.println();
            int choice = UIHelper.getIntInput("Enter your choice:");

            switch (choice) {
                case 1:
                    bookingService.viewAvailableRooms();
                    UIHelper.pause();
                    break;
                case 2:
                    searchByRoomType();
                    break;
                case 3:
                    searchByPriceRange();
                    break;
                case 4:
                    makeBooking();
                    break;
                case 5:
                    bookingService.viewMyBookings(currentCustomerId);
                    UIHelper.pause();
                    break;
                case 6:
                    cancelBooking();
                    break;
                case 7:
                    makePayment();
                    break;
                case 0:
                    UIHelper.printInfo("Thank you for using our service!");
                    currentCustomerId = null;
                    return;
                default:
                    UIHelper.printError("Invalid choice! Please try again.");
                    UIHelper.pause();
            }
        }
    }

    /**
     * Customer login or registration
     */
    private boolean customerLoginOrRegister() {
        UIHelper.clearScreen();
        UIHelper.printHeader("GUEST ACCESS");

        UIHelper.printMenuItem("1", "I'm a New Customer (Register)");
        UIHelper.printMenuItem("2", "I'm a Returning Customer (Login)");
        UIHelper.printMenuItem("0", "Go Back");

        System.out.println();
        int choice = UIHelper.getIntInput("Enter your choice:");

        switch (choice) {
            case 1:
                registerNewCustomer();
                return currentCustomerId != null;
            case 2:
                loginExistingCustomer();
                return currentCustomerId != null;
            case 0:
                return false;
            default:
                UIHelper.printError("Invalid choice!");
                return false;
        }
    }

    /**
     * Register a new customer
     */
    private void registerNewCustomer() {
        UIHelper.clearScreen();
        UIHelper.printHeader("CUSTOMER REGISTRATION");

        String name = UIHelper.getInput("Full Name:");
        String email = UIHelper.getInput("Email Address:");
        String phoneNumber = UIHelper.getInput("Phone Number:");
        String address = UIHelper.getInput("Address:");

        currentCustomerId = bookingService.registerCustomer(name, email, phoneNumber, address);

        if (currentCustomerId != null) {
            System.out.println("\n" + UIHelper.BOLD_GREEN + "IMPORTANT: Please save your Customer ID: " +
                    currentCustomerId + UIHelper.RESET);
            System.out.println(UIHelper.YELLOW + "You will need this ID to log in next time." + UIHelper.RESET);
        }

        UIHelper.pause();
    }

    /**
     * Login existing customer
     */
    private void loginExistingCustomer() {
        UIHelper.clearScreen();
        UIHelper.printHeader("CUSTOMER LOGIN");

        String customerId = UIHelper.getInput("Enter your Customer ID:");
        Customer customer = bookingService.getCustomerById(customerId);

        if (customer != null) {
            currentCustomerId = customerId;
            UIHelper.printSuccess("Welcome back, " + customer.getName() + "!");
        } else {
            UIHelper.printError("Customer ID not found!");
        }

        UIHelper.pause();
    }

    /**
     * Search rooms by type
     */
    private void searchByRoomType() {
        UIHelper.clearScreen();
        UIHelper.printHeader("SEARCH BY ROOM TYPE");

        UIHelper.printMenuItem("1", "Single");
        UIHelper.printMenuItem("2", "Double");
        UIHelper.printMenuItem("3", "Suite");
        UIHelper.printMenuItem("4", "Deluxe");

        System.out.println();
        int choice = UIHelper.getIntInput("Select room type:");

        String roomType = "";
        switch (choice) {
            case 1:
                roomType = "Single";
                break;
            case 2:
                roomType = "Double";
                break;
            case 3:
                roomType = "Suite";
                break;
            case 4:
                roomType = "Deluxe";
                break;
            default:
                UIHelper.printError("Invalid choice!");
                UIHelper.pause();
                return;
        }

        bookingService.searchRoomsByType(roomType);
        UIHelper.pause();
    }

    /**
     * Search rooms by price range
     */
    private void searchByPriceRange() {
        UIHelper.clearScreen();
        UIHelper.printHeader("SEARCH BY PRICE RANGE");

        double minPrice = UIHelper.getDoubleInput("Minimum Price (₱):");
        double maxPrice = UIHelper.getDoubleInput("Maximum Price (₱):");

        if (minPrice > maxPrice) {
            UIHelper.printError("Minimum price cannot be greater than maximum price!");
            UIHelper.pause();
            return;
        }

        bookingService.searchRoomsByPriceRange(minPrice, maxPrice);
        UIHelper.pause();
    }

    /**
     * Make a booking
     */
    private void makeBooking() {
        UIHelper.clearScreen();
        UIHelper.printHeader("MAKE A BOOKING");

        String roomId = UIHelper.getInput("Enter Room ID:");

        System.out.println("\n" + UIHelper.CYAN + "Date format: yyyy-MM-dd (example: 2026-02-15)" + UIHelper.RESET);
        String checkInDate = UIHelper.getInput("Check-In Date:");
        String checkOutDate = UIHelper.getInput("Check-Out Date:");

        String bookingId = bookingService.createBooking(currentCustomerId, roomId, checkInDate, checkOutDate);

        if (bookingId != null) {
            System.out.println("\n" + UIHelper.BOLD_YELLOW + "Payment Information:" + UIHelper.RESET);
            System.out.println("You can make payment now or later from the 'Make a Payment' menu.");

            if (UIHelper.getConfirmation("Would you like to make payment now?")) {
                makePaymentForBooking(bookingId);
            }
        }

        UIHelper.pause();
    }

    /**
     * Cancel a booking
     */
    private void cancelBooking() {
        UIHelper.clearScreen();
        UIHelper.printHeader("CANCEL BOOKING");

        bookingService.viewMyBookings(currentCustomerId);
        System.out.println();

        String bookingId = UIHelper.getInput("Enter Booking ID to cancel:");

        if (UIHelper.getConfirmation("Are you sure you want to cancel this booking?")) {
            bookingService.cancelBooking(bookingId, currentCustomerId);
        } else {
            UIHelper.printInfo("Cancellation aborted.");
        }

        UIHelper.pause();
    }

    /**
     * Make a payment
     */
    private void makePayment() {
        UIHelper.clearScreen();
        UIHelper.printHeader("MAKE A PAYMENT");

        bookingService.viewMyBookings(currentCustomerId);
        System.out.println();

        String bookingId = UIHelper.getInput("Enter Booking ID to pay:");

        makePaymentForBooking(bookingId);
        UIHelper.pause();
    }

    /**
     * Make payment for a specific booking
     */
    private void makePaymentForBooking(String bookingId) {
        System.out.println("\n" + UIHelper.BOLD_YELLOW + "Payment Methods:" + UIHelper.RESET);
        UIHelper.printMenuItem("1", "Cash");
        UIHelper.printMenuItem("2", "Credit/Debit Card");
        UIHelper.printMenuItem("3", "Online Transfer");

        System.out.println();
        int choice = UIHelper.getIntInput("Select payment method:");

        String paymentMethod = "";
        switch (choice) {
            case 1:
                paymentMethod = "Cash";
                break;
            case 2:
                paymentMethod = "Card";
                break;
            case 3:
                paymentMethod = "Online";
                break;
            default:
                UIHelper.printError("Invalid payment method!");
                return;
        }

        bookingService.makePayment(bookingId, currentCustomerId, paymentMethod);
    }
}
