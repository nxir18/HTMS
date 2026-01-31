package common.model;

/**
 * Room - Represents a hotel room
 */
public class Room {
    private String roomId;
    private String roomNumber;
    private String roomType; // Single, Double, Suite, Deluxe
    private double pricePerNight;
    private int floor;
    private int maxOccupancy;
    private boolean isAvailable;
    private String amenities; // Comma-separated: WiFi, TV, AC, MiniBar, etc.

    // Constructors
    public Room() {
    }

    public Room(String roomId, String roomNumber, String roomType, double pricePerNight,
            int floor, int maxOccupancy, boolean isAvailable, String amenities) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.floor = floor;
        this.maxOccupancy = maxOccupancy;
        this.isAvailable = isAvailable;
        this.amenities = amenities;
    }

    // Getters and Setters
    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public int getMaxOccupancy() {
        return maxOccupancy;
    }

    public void setMaxOccupancy(int maxOccupancy) {
        this.maxOccupancy = maxOccupancy;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getAmenities() {
        return amenities;
    }

    public void setAmenities(String amenities) {
        this.amenities = amenities;
    }

    /**
     * Convert room to file format (pipe-delimited)
     */
    public String toFileFormat() {
        return String.format("%s|%s|%s|%.2f|%d|%d|%b|%s",
                roomId, roomNumber, roomType, pricePerNight, floor, maxOccupancy, isAvailable, amenities);
    }

    /**
     * Create room from file format (pipe-delimited)
     */
    public static Room fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 8) {
            return new Room(
                    parts[0], // roomId
                    parts[1], // roomNumber
                    parts[2], // roomType
                    Double.parseDouble(parts[3]), // pricePerNight
                    Integer.parseInt(parts[4]), // floor
                    Integer.parseInt(parts[5]), // maxOccupancy
                    Boolean.parseBoolean(parts[6]), // isAvailable
                    parts[7] // amenities
            );
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("Room %s [%s] - %s | ₱%.2f/night | Floor %d | Max: %d guests | %s | Amenities: %s",
                roomId, roomNumber, roomType, pricePerNight, floor, maxOccupancy,
                isAvailable ? "Available" : "Occupied", amenities);
    }
}
