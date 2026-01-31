package admin.service;

import common.model.Room;
import common.model.Customer;
import common.model.Booking;
import common.model.Payment;
import common.filehandler.TransactionFileHandler;
import common.utils.UIHelper;

import java.util.List;
import java.util.stream.Collectors;

/**
 * AdminService - Business logic for administrator operations
 */
public class AdminService {

    // ==================== ROOM MANAGEMENT ====================

    /**
     * Add a new room
     */
    public void addRoom(String roomNumber, String roomType, double pricePerNight,
            int floor, int maxOccupancy, String amenities) {
        String roomId = TransactionFileHandler.generateRoomId();
        Room room = new Room(roomId, roomNumber, roomType, pricePerNight,
                floor, maxOccupancy, true, amenities);
        TransactionFileHandler.addRoom(room);
        UIHelper.printSuccess("Room " + roomNumber + " added successfully! (ID: " + roomId + ")");
    }

    /**
     * Edit an existing room
     */
    public boolean editRoom(String roomId, String roomNumber, String roomType, double pricePerNight,
            int floor, int maxOccupancy, boolean isAvailable, String amenities) {
        Room room = new Room(roomId, roomNumber, roomType, pricePerNight,
                floor, maxOccupancy, isAvailable, amenities);
        boolean success = TransactionFileHandler.updateRoom(room);
        if (success) {
            UIHelper.printSuccess("Room " + roomNumber + " updated successfully!");
        } else {
            UIHelper.printError("Room not found!");
        }
        return success;
    }

    /**
     * Delete a room
     */
    public boolean deleteRoom(String roomId) {
        // Check if room has active bookings
        List<Booking> bookings = TransactionFileHandler.loadBookings();
        boolean hasActiveBookings = bookings.stream()
                .anyMatch(b -> b.getRoomId().equals(roomId) &&
                        b.getBookingStatus().equals("Confirmed"));

        if (hasActiveBookings) {
            UIHelper.printError("Cannot delete room with active bookings!");
            return false;
        }

        boolean success = TransactionFileHandler.deleteRoom(roomId);
        if (success) {
            UIHelper.printSuccess("Room deleted successfully!");
        } else {
            UIHelper.printError("Room not found!");
        }
        return success;
    }

    /**
     * View all rooms
     */
    public void viewAllRooms() {
        List<Room> rooms = TransactionFileHandler.loadRooms();

        if (rooms.isEmpty()) {
            UIHelper.printWarning("No rooms found in the system.");
            return;
        }

        UIHelper.printHeader("ALL ROOMS");
        UIHelper.printTableHeader("Room ID", "Number", "Type", "Price/Night", "Status");

        for (Room room : rooms) {
            UIHelper.printTableRow(
                    room.getRoomId(),
                    room.getRoomNumber(),
                    room.getRoomType(),
                    String.format("₱%.2f", room.getPricePerNight()),
                    room.isAvailable() ? "Available" : "Occupied");
        }

        UIHelper.printTableFooter(5);
        UIHelper.printInfo("Total rooms: " + rooms.size());
    }

    /**
     * View available rooms
     */
    public List<Room> getAvailableRooms() {
        List<Room> allRooms = TransactionFileHandler.loadRooms();
        return allRooms.stream()
                .filter(Room::isAvailable)
                .collect(Collectors.toList());
    }

    /**
     * Set room availability
     */
    public boolean setRoomAvailability(String roomId, boolean isAvailable) {
        Room room = TransactionFileHandler.findRoomById(roomId);
        if (room != null) {
            room.setAvailable(isAvailable);
            return TransactionFileHandler.updateRoom(room);
        }
        return false;
    }

    // ==================== CUSTOMER VIEWING ====================

    /**
     * View all customers
     */
    public void viewAllCustomers() {
        List<Customer> customers = TransactionFileHandler.loadCustomers();

        if (customers.isEmpty()) {
            UIHelper.printWarning("No customers found in the system.");
            return;
        }

        UIHelper.printHeader("ALL CUSTOMERS");
        UIHelper.printTableHeader("Customer ID", "Name", "Email", "Phone", "Registered");

        for (Customer customer : customers) {
            UIHelper.printTableRow(
                    customer.getCustomerId(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhoneNumber(),
                    customer.getRegistrationDate());
        }

        UIHelper.printTableFooter(5);
        UIHelper.printInfo("Total customers: " + customers.size());
    }

    // ==================== BOOKING MANAGEMENT ====================

    /**
     * View all bookings
     */
    public void viewAllBookings() {
        List<Booking> bookings = TransactionFileHandler.loadBookings();

        if (bookings.isEmpty()) {
            UIHelper.printWarning("No bookings found in the system.");
            return;
        }

        UIHelper.printHeader("ALL BOOKINGS");
        UIHelper.printTableHeader("Booking ID", "Customer", "Room", "Check-In", "Status");

        for (Booking booking : bookings) {
            Customer customer = TransactionFileHandler.findCustomerById(booking.getCustomerId());
            Room room = TransactionFileHandler.findRoomById(booking.getRoomId());

            UIHelper.printTableRow(
                    booking.getBookingId(),
                    customer != null ? customer.getName() : booking.getCustomerId(),
                    room != null ? room.getRoomNumber() : booking.getRoomId(),
                    booking.getCheckInDate(),
                    booking.getBookingStatus());
        }

        UIHelper.printTableFooter(5);
        UIHelper.printInfo("Total bookings: " + bookings.size());
    }

    /**
     * View bookings by status
     */
    public void viewBookingsByStatus(String status) {
        List<Booking> allBookings = TransactionFileHandler.loadBookings();
        List<Booking> filteredBookings = allBookings.stream()
                .filter(b -> b.getBookingStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());

        if (filteredBookings.isEmpty()) {
            UIHelper.printWarning("No " + status + " bookings found.");
            return;
        }

        UIHelper.printHeader(status.toUpperCase() + " BOOKINGS");
        UIHelper.printTableHeader("Booking ID", "Customer", "Room", "Check-In", "Amount");

        for (Booking booking : filteredBookings) {
            Customer customer = TransactionFileHandler.findCustomerById(booking.getCustomerId());
            Room room = TransactionFileHandler.findRoomById(booking.getRoomId());

            UIHelper.printTableRow(
                    booking.getBookingId(),
                    customer != null ? customer.getName() : booking.getCustomerId(),
                    room != null ? room.getRoomNumber() : booking.getRoomId(),
                    booking.getCheckInDate(),
                    String.format("₱%.2f", booking.getTotalAmount()));
        }

        UIHelper.printTableFooter(5);
    }

    // ==================== REPORTS ====================

    /**
     * Generate revenue report
     */
    public void generateRevenueReport() {
        List<Booking> bookings = TransactionFileHandler.loadBookings();
        List<Payment> payments = TransactionFileHandler.loadPayments();

        double totalRevenue = 0;
        double paidAmount = 0;
        double pendingAmount = 0;

        for (Booking booking : bookings) {
            if (!booking.getBookingStatus().equals("Cancelled")) {
                totalRevenue += booking.getTotalAmount();
                if (booking.isPaid()) {
                    paidAmount += booking.getTotalAmount();
                } else {
                    pendingAmount += booking.getTotalAmount();
                }
            }
        }

        UIHelper.printHeader("REVENUE REPORT");
        System.out.println(UIHelper.BOLD_CYAN + "  Total Bookings:    " + UIHelper.RESET + bookings.size());
        System.out.println(
                UIHelper.BOLD_GREEN + "  Total Revenue:     " + UIHelper.RESET + String.format("₱%.2f", totalRevenue));
        System.out.println(
                UIHelper.BOLD_GREEN + "  Paid Amount:       " + UIHelper.RESET + String.format("₱%.2f", paidAmount));
        System.out.println(UIHelper.BOLD_YELLOW + "  Pending Amount:    " + UIHelper.RESET
                + String.format("₱%.2f", pendingAmount));
        System.out.println(UIHelper.BOLD_BLUE + "  Total Payments:    " + UIHelper.RESET + payments.size());
        System.out.println();
    }

    /**
     * Generate occupancy report
     */
    public void generateOccupancyReport() {
        List<Room> rooms = TransactionFileHandler.loadRooms();

        int totalRooms = rooms.size();
        long occupiedRooms = rooms.stream().filter(r -> !r.isAvailable()).count();
        long availableRooms = rooms.stream().filter(Room::isAvailable).count();
        double occupancyRate = totalRooms > 0 ? (occupiedRooms * 100.0 / totalRooms) : 0;

        UIHelper.printHeader("OCCUPANCY REPORT");
        System.out.println(UIHelper.BOLD_CYAN + "  Total Rooms:       " + UIHelper.RESET + totalRooms);
        System.out.println(UIHelper.BOLD_RED + "  Occupied Rooms:    " + UIHelper.RESET + occupiedRooms);
        System.out.println(UIHelper.BOLD_GREEN + "  Available Rooms:   " + UIHelper.RESET + availableRooms);
        System.out.println(UIHelper.BOLD_PURPLE + "  Occupancy Rate:    " + UIHelper.RESET
                + String.format("%.1f%%", occupancyRate));
        System.out.println();
    }

    /**
     * Generate room type statistics
     */
    public void generateRoomTypeStats() {
        List<Room> rooms = TransactionFileHandler.loadRooms();
        List<Booking> bookings = TransactionFileHandler.loadBookings();

        UIHelper.printHeader("ROOM TYPE STATISTICS");
        UIHelper.printTableHeader("Room Type", "Total", "Available", "Occupied", "Bookings");

        String[] roomTypes = { "Single", "Double", "Suite", "Deluxe" };

        for (String type : roomTypes) {
            List<Room> typeRooms = rooms.stream()
                    .filter(r -> r.getRoomType().equalsIgnoreCase(type))
                    .collect(Collectors.toList());

            if (!typeRooms.isEmpty()) {
                long total = typeRooms.size();
                long available = typeRooms.stream().filter(Room::isAvailable).count();
                long occupied = total - available;

                long typeBookings = bookings.stream()
                        .filter(b -> {
                            Room room = TransactionFileHandler.findRoomById(b.getRoomId());
                            return room != null && room.getRoomType().equalsIgnoreCase(type);
                        })
                        .count();

                UIHelper.printTableRow(
                        type,
                        String.valueOf(total),
                        String.valueOf(available),
                        String.valueOf(occupied),
                        String.valueOf(typeBookings));
            }
        }

        UIHelper.printTableFooter(5);
    }
}
