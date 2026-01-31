package common.filehandler;

import common.model.Room;
import common.model.Customer;
import common.model.Booking;
import common.model.Payment;
import common.utils.DateHelper;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TransactionFileHandler - Comprehensive file I/O operations for all entities
 */
public class TransactionFileHandler {

    // File paths
    private static final String DATA_DIR = "data/";
    private static final String MASTER_DIR = DATA_DIR + "master/";
    private static final String TRANS_DIR = DATA_DIR + "transactions/";

    private static final String ROOMS_FILE = MASTER_DIR + "rooms.txt";
    private static final String CUSTOMERS_FILE = MASTER_DIR + "customers.txt";
    private static final String BOOKINGS_FILE = TRANS_DIR + "bookings.txt";
    private static final String PAYMENTS_FILE = TRANS_DIR + "payments.txt";

    /**
     * Initialize data directories and files if they don't exist
     */
    public static void initializeDataFiles() {
        try {
            // Create directories
            new File(MASTER_DIR).mkdirs();
            new File(TRANS_DIR).mkdirs();

            // Create files if they don't exist
            createFileIfNotExists(ROOMS_FILE);
            createFileIfNotExists(CUSTOMERS_FILE);
            createFileIfNotExists(BOOKINGS_FILE);
            createFileIfNotExists(PAYMENTS_FILE);

        } catch (Exception e) {
            System.err.println("Error initializing data files: " + e.getMessage());
        }
    }

    /**
     * Create a file if it doesn't exist
     */
    private static void createFileIfNotExists(String filepath) throws IOException {
        File file = new File(filepath);
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    // ==================== ROOM OPERATIONS ====================

    /**
     * Load all rooms from file
     */
    public static List<Room> loadRooms() {
        List<Room> rooms = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    Room room = Room.fromFileFormat(line);
                    if (room != null) {
                        rooms.add(room);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading rooms: " + e.getMessage());
        }
        return rooms;
    }

    /**
     * Save all rooms to file
     */
    public static void saveRooms(List<Room> rooms) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ROOMS_FILE))) {
            bw.write(
                    "# Room Data - Format: roomId|roomNumber|roomType|pricePerNight|floor|maxOccupancy|isAvailable|amenities\n");
            for (Room room : rooms) {
                bw.write(room.toFileFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving rooms: " + e.getMessage());
        }
    }

    /**
     * Add a new room
     */
    public static void addRoom(Room room) {
        List<Room> rooms = loadRooms();
        rooms.add(room);
        saveRooms(rooms);
    }

    /**
     * Update an existing room
     */
    public static boolean updateRoom(Room updatedRoom) {
        List<Room> rooms = loadRooms();
        boolean found = false;
        for (int i = 0; i < rooms.size(); i++) {
            if (rooms.get(i).getRoomId().equals(updatedRoom.getRoomId())) {
                rooms.set(i, updatedRoom);
                found = true;
                break;
            }
        }
        if (found) {
            saveRooms(rooms);
        }
        return found;
    }

    /**
     * Delete a room
     */
    public static boolean deleteRoom(String roomId) {
        List<Room> rooms = loadRooms();
        boolean removed = rooms.removeIf(room -> room.getRoomId().equals(roomId));
        if (removed) {
            saveRooms(rooms);
        }
        return removed;
    }

    /**
     * Find room by ID
     */
    public static Room findRoomById(String roomId) {
        List<Room> rooms = loadRooms();
        return rooms.stream()
                .filter(room -> room.getRoomId().equals(roomId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Generate next room ID
     */
    public static String generateRoomId() {
        List<Room> rooms = loadRooms();
        int maxId = 0;
        for (Room room : rooms) {
            String id = room.getRoomId().substring(1); // Remove 'R' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("R%03d", maxId + 1);
    }

    // ==================== CUSTOMER OPERATIONS ====================

    /**
     * Load all customers from file
     */
    public static List<Customer> loadCustomers() {
        List<Customer> customers = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    Customer customer = Customer.fromFileFormat(line);
                    if (customer != null) {
                        customers.add(customer);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading customers: " + e.getMessage());
        }
        return customers;
    }

    /**
     * Save all customers to file
     */
    public static void saveCustomers(List<Customer> customers) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CUSTOMERS_FILE))) {
            bw.write("# Customer Data - Format: customerId|name|email|phoneNumber|address|registrationDate\n");
            for (Customer customer : customers) {
                bw.write(customer.toFileFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving customers: " + e.getMessage());
        }
    }

    /**
     * Add a new customer
     */
    public static void addCustomer(Customer customer) {
        List<Customer> customers = loadCustomers();
        customers.add(customer);
        saveCustomers(customers);
    }

    /**
     * Find customer by ID
     */
    public static Customer findCustomerById(String customerId) {
        List<Customer> customers = loadCustomers();
        return customers.stream()
                .filter(customer -> customer.getCustomerId().equals(customerId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Generate next customer ID
     */
    public static String generateCustomerId() {
        List<Customer> customers = loadCustomers();
        int maxId = 0;
        for (Customer customer : customers) {
            String id = customer.getCustomerId().substring(1); // Remove 'C' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("C%03d", maxId + 1);
    }

    // ==================== BOOKING OPERATIONS ====================

    /**
     * Load all bookings from file
     */
    public static List<Booking> loadBookings() {
        List<Booking> bookings = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    Booking booking = Booking.fromFileFormat(line);
                    if (booking != null) {
                        bookings.add(booking);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading bookings: " + e.getMessage());
        }
        return bookings;
    }

    /**
     * Save all bookings to file
     */
    public static void saveBookings(List<Booking> bookings) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            bw.write(
                    "# Booking Data - Format: bookingId|customerId|roomId|checkInDate|checkOutDate|numberOfNights|totalAmount|bookingStatus|bookingDate|isPaid\n");
            for (Booking booking : bookings) {
                bw.write(booking.toFileFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving bookings: " + e.getMessage());
        }
    }

    /**
     * Add a new booking
     */
    public static void addBooking(Booking booking) {
        List<Booking> bookings = loadBookings();
        bookings.add(booking);
        saveBookings(bookings);
    }

    /**
     * Update an existing booking
     */
    public static boolean updateBooking(Booking updatedBooking) {
        List<Booking> bookings = loadBookings();
        boolean found = false;
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId().equals(updatedBooking.getBookingId())) {
                bookings.set(i, updatedBooking);
                found = true;
                break;
            }
        }
        if (found) {
            saveBookings(bookings);
        }
        return found;
    }

    /**
     * Find booking by ID
     */
    public static Booking findBookingById(String bookingId) {
        List<Booking> bookings = loadBookings();
        return bookings.stream()
                .filter(booking -> booking.getBookingId().equals(bookingId))
                .findFirst()
                .orElse(null);
    }

    /**
     * Generate next booking ID
     */
    public static String generateBookingId() {
        List<Booking> bookings = loadBookings();
        int maxId = 0;
        for (Booking booking : bookings) {
            String id = booking.getBookingId().substring(1); // Remove 'B' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("B%03d", maxId + 1);
    }

    // ==================== PAYMENT OPERATIONS ====================

    /**
     * Load all payments from file
     */
    public static List<Payment> loadPayments() {
        List<Payment> payments = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(PAYMENTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    Payment payment = Payment.fromFileFormat(line);
                    if (payment != null) {
                        payments.add(payment);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading payments: " + e.getMessage());
        }
        return payments;
    }

    /**
     * Save all payments to file
     */
    public static void savePayments(List<Payment> payments) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PAYMENTS_FILE))) {
            bw.write("# Payment Data - Format: paymentId|bookingId|amount|paymentMethod|paymentDate|status\n");
            for (Payment payment : payments) {
                bw.write(payment.toFileFormat());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving payments: " + e.getMessage());
        }
    }

    /**
     * Add a new payment
     */
    public static void addPayment(Payment payment) {
        List<Payment> payments = loadPayments();
        payments.add(payment);
        savePayments(payments);
    }

    /**
     * Generate next payment ID
     */
    public static String generatePaymentId() {
        List<Payment> payments = loadPayments();
        int maxId = 0;
        for (Payment payment : payments) {
            String id = payment.getPaymentId().substring(1); // Remove 'P' prefix
            try {
                int numId = Integer.parseInt(id);
                if (numId > maxId) {
                    maxId = numId;
                }
            } catch (NumberFormatException e) {
                // Skip invalid IDs
            }
        }
        return String.format("P%03d", maxId + 1);
    }
}
