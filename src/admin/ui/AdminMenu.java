package admin.ui;

import admin.service.AdminService;
import common.model.Room;
import common.filehandler.TransactionFileHandler;
import common.utils.UIHelper;

/**
 * AdminMenu - Administrator user interface
 */
public class AdminMenu {

    private AdminService adminService;
    private static final String ADMIN_PASSWORD = "admin123";

    public AdminMenu() {
        this.adminService = new AdminService();
    }

    /**
     * Admin login
     */
    public boolean login() {
        UIHelper.printHeader("ADMINISTRATOR LOGIN");
        String password = UIHelper.getInput("Enter admin password:");

        if (password.equals(ADMIN_PASSWORD)) {
            UIHelper.printSuccess("Login successful!");
            return true;
        } else {
            UIHelper.printError("Invalid password!");
            return false;
        }
    }

    /**
     * Display admin menu
     */
    public void displayMenu() {
        while (true) {
            UIHelper.clearScreen();
            UIHelper.printHeader("ADMINISTRATOR CONTROL PANEL");

            UIHelper.printSectionHeader(" 🏨 ROOM MANAGEMENT ");
            UIHelper.printMenuItemWithIcon("1", "Add New Room", "➕");
            UIHelper.printMenuItemWithIcon("2", "Edit Room", "✏");
            UIHelper.printMenuItemWithIcon("3", "Delete Room", "🗑");
            UIHelper.printMenuItemWithIcon("4", "View All Rooms", "👁");

            UIHelper.printSectionHeader(" 👥 CUSTOMER & BOOKING ");
            UIHelper.printMenuItemWithIcon("5", "View All Customers", "📇");
            UIHelper.printMenuItemWithIcon("6", "View All Bookings", "📋");
            UIHelper.printMenuItemWithIcon("7", "View Bookings by Status", "🔍");

            UIHelper.printSectionHeader(" 📊 REPORTS & ANALYTICS ");
            UIHelper.printMenuItemWithIcon("8", "Revenue Report", "💰");
            UIHelper.printMenuItemWithIcon("9", "Occupancy Report", "📈");
            UIHelper.printMenuItemWithIcon("10", "Room Type Statistics", "📊");

            UIHelper.printSectionHeader(" ⚙ SYSTEM ");
            UIHelper.printMenuItemWithIcon("0", "Logout", "🚪");

            System.out.println();
            int choice = UIHelper.getIntInput("Enter your choice:");

            switch (choice) {
                case 1:
                    addRoom();
                    break;
                case 2:
                    editRoom();
                    break;
                case 3:
                    deleteRoom();
                    break;
                case 4:
                    adminService.viewAllRooms();
                    UIHelper.pause();
                    break;
                case 5:
                    adminService.viewAllCustomers();
                    UIHelper.pause();
                    break;
                case 6:
                    adminService.viewAllBookings();
                    UIHelper.pause();
                    break;
                case 7:
                    viewBookingsByStatus();
                    break;
                case 8:
                    adminService.generateRevenueReport();
                    UIHelper.pause();
                    break;
                case 9:
                    adminService.generateOccupancyReport();
                    UIHelper.pause();
                    break;
                case 10:
                    adminService.generateRoomTypeStats();
                    UIHelper.pause();
                    break;
                case 0:
                    UIHelper.printInfo("Logging out...");
                    return;
                default:
                    UIHelper.printError("Invalid choice! Please try again.");
                    UIHelper.pause();
            }
        }
    }

    /**
     * Add a new room
     */
    private void addRoom() {
        UIHelper.clearScreen();
        UIHelper.printHeader("ADD NEW ROOM");

        String roomNumber = UIHelper.getInput("Room Number:");

        System.out.println("\nRoom Types: Single, Double, Suite, Deluxe");
        String roomType = UIHelper.getInput("Room Type:");

        double pricePerNight = UIHelper.getDoubleInput("Price per Night (₱):");
        int floor = UIHelper.getIntInput("Floor Number:");
        int maxOccupancy = UIHelper.getIntInput("Max Occupancy:");

        System.out.println("\nSuggested amenities: WiFi, TV, AC, MiniBar, Balcony, Bathtub, etc.");
        String amenities = UIHelper.getInput("Amenities (comma-separated):");

        adminService.addRoom(roomNumber, roomType, pricePerNight, floor, maxOccupancy, amenities);
        UIHelper.pause();
    }

    /**
     * Edit an existing room
     */
    private void editRoom() {
        UIHelper.clearScreen();
        UIHelper.printHeader("EDIT ROOM");

        String roomId = UIHelper.getInput("Enter Room ID to edit:");
        Room room = TransactionFileHandler.findRoomById(roomId);

        if (room == null) {
            UIHelper.printError("Room not found!");
            UIHelper.pause();
            return;
        }

        // Display current details
        System.out.println("\n" + UIHelper.BOLD_CYAN + "Current Details:" + UIHelper.RESET);
        System.out.println(room);
        System.out.println();

        // Get new details (press Enter to keep current value)
        System.out.println(UIHelper.YELLOW + "Press Enter to keep current value" + UIHelper.RESET);

        String roomNumber = UIHelper.getInput("Room Number [" + room.getRoomNumber() + "]:");
        if (roomNumber.isEmpty())
            roomNumber = room.getRoomNumber();

        String roomType = UIHelper.getInput("Room Type [" + room.getRoomType() + "]:");
        if (roomType.isEmpty())
            roomType = room.getRoomType();

        String priceInput = UIHelper.getInput("Price per Night [" + room.getPricePerNight() + "]:");
        double pricePerNight = priceInput.isEmpty() ? room.getPricePerNight() : Double.parseDouble(priceInput);

        String floorInput = UIHelper.getInput("Floor [" + room.getFloor() + "]:");
        int floor = floorInput.isEmpty() ? room.getFloor() : Integer.parseInt(floorInput);

        String maxOccInput = UIHelper.getInput("Max Occupancy [" + room.getMaxOccupancy() + "]:");
        int maxOccupancy = maxOccInput.isEmpty() ? room.getMaxOccupancy() : Integer.parseInt(maxOccInput);

        System.out.println("\nAvailability: " + (room.isAvailable() ? "Available" : "Occupied"));
        boolean isAvailable = UIHelper.getConfirmation("Is Available?");

        String amenities = UIHelper.getInput("Amenities [" + room.getAmenities() + "]:");
        if (amenities.isEmpty())
            amenities = room.getAmenities();

        adminService.editRoom(roomId, roomNumber, roomType, pricePerNight, floor, maxOccupancy, isAvailable, amenities);
        UIHelper.pause();
    }

    /**
     * Delete a room
     */
    private void deleteRoom() {
        UIHelper.clearScreen();
        UIHelper.printHeader("DELETE ROOM");

        String roomId = UIHelper.getInput("Enter Room ID to delete:");
        Room room = TransactionFileHandler.findRoomById(roomId);

        if (room == null) {
            UIHelper.printError("Room not found!");
            UIHelper.pause();
            return;
        }

        System.out.println("\n" + UIHelper.BOLD_RED + "Room to delete:" + UIHelper.RESET);
        System.out.println(room);
        System.out.println();

        if (UIHelper.getConfirmation("Are you sure you want to delete this room?")) {
            adminService.deleteRoom(roomId);
        } else {
            UIHelper.printInfo("Deletion cancelled.");
        }

        UIHelper.pause();
    }

    /**
     * View bookings by status
     */
    private void viewBookingsByStatus() {
        UIHelper.clearScreen();
        UIHelper.printHeader("VIEW BOOKINGS BY STATUS");

        System.out.println("  1. Confirmed");
        System.out.println("  2. Cancelled");
        System.out.println("  3. Completed");

        int choice = UIHelper.getIntInput("\nSelect status:");

        String status = "";
        switch (choice) {
            case 1:
                status = "Confirmed";
                break;
            case 2:
                status = "Cancelled";
                break;
            case 3:
                status = "Completed";
                break;
            default:
                UIHelper.printError("Invalid choice!");
                UIHelper.pause();
                return;
        }

        adminService.viewBookingsByStatus(status);
        UIHelper.pause();
    }
}
