package gui.guest;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.List;
import gui.LuxuryTheme;
import common.model.Room;
import common.model.Customer;
import common.filehandler.TransactionFileHandler;

/**
 * RoomBrowserPanel - Browse available suites with card layout
 */
public class RoomBrowserPanel extends JPanel {

    private Customer currentCustomer;
    private JPanel roomsPanel;

    public RoomBrowserPanel(Customer customer) {
        this.currentCustomer = customer;
        setLayout(new BorderLayout(20, 20));
        setBackground(LuxuryTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initComponents();
        loadRooms();
    }

    private void initComponents() {
        // Top panel with title
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(LuxuryTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("Available Luxury Suites");
        titleLabel.setFont(LuxuryTheme.SUBHEADER_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton refreshButton = LuxuryTheme.createSecondaryButton("Refresh");
        refreshButton.addActionListener(e -> loadRooms());
        topPanel.add(refreshButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Rooms panel with scroll
        roomsPanel = new JPanel();
        roomsPanel.setLayout(new GridLayout(0, 2, 20, 20)); // 2 columns
        roomsPanel.setBackground(LuxuryTheme.BACKGROUND);

        JScrollPane scrollPane = new JScrollPane(roomsPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void loadRooms() {
        roomsPanel.removeAll();

        List<Room> rooms = TransactionFileHandler.loadRooms();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                roomsPanel.add(createRoomCard(room));
            }
        }

        if (roomsPanel.getComponentCount() == 0) {
            JLabel noRoomsLabel = new JLabel("No suites available at the moment.");
            noRoomsLabel.setFont(LuxuryTheme.TITLE_FONT);
            noRoomsLabel.setForeground(LuxuryTheme.TEXT_MEDIUM);
            noRoomsLabel.setHorizontalAlignment(SwingConstants.CENTER);
            roomsPanel.add(noRoomsLabel);
        }

        roomsPanel.revalidate();
        roomsPanel.repaint();
    }

    private JPanel createRoomCard(Room room) {
        JPanel card = new JPanel(new BorderLayout(15, 15));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(LuxuryTheme.GOLD, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)));

        // Determine if VIP
        boolean isVIP = room.getPricePerNight() >= 4500 ||
                room.getRoomType().equalsIgnoreCase("Deluxe") ||
                room.getRoomType().toLowerCase().contains("presidential");

        // Header with room number and type
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);

        JLabel roomLabel = new JLabel(
                (isVIP ? "♔ " : "") + room.getRoomType().toUpperCase() + " " + room.getRoomNumber());
        roomLabel.setFont(new Font("Georgia", Font.BOLD, 20));
        roomLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        headerPanel.add(roomLabel, BorderLayout.WEST);

        if (isVIP) {
            JLabel vipLabel = new JLabel(" VIP ");
            vipLabel.setFont(new Font("Arial", Font.BOLD, 12));
            vipLabel.setForeground(Color.WHITE);
            vipLabel.setBackground(LuxuryTheme.VIP_RED);
            vipLabel.setOpaque(true);
            vipLabel.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
            headerPanel.add(vipLabel, BorderLayout.EAST);
        }

        card.add(headerPanel, BorderLayout.NORTH);

        // Details panel
        JPanel detailsPanel = new JPanel(new GridLayout(4, 1, 5, 8));
        detailsPanel.setBackground(Color.WHITE);

        detailsPanel.add(createDetailLabel("✧ Nightly Rate:", String.format("₱%,.2f", room.getPricePerNight())));
        detailsPanel.add(
                createDetailLabel("◆ Floor:", (room.getFloor() == 1 ? "Ground Floor" : "Floor " + room.getFloor())));
        detailsPanel.add(createDetailLabel("♔ Max Guests:", String.valueOf(room.getMaxOccupancy())));
        detailsPanel.add(createDetailLabel("✨ Amenities:", truncate(room.getAmenities(), 40)));

        card.add(detailsPanel, BorderLayout.CENTER);

        // Book button
        JButton bookButton = LuxuryTheme.createLuxuryButton("Book Now");
        bookButton.setPreferredSize(new Dimension(120, 35));
        bookButton.addActionListener(e -> bookRoom(room));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(bookButton);
        card.add(buttonPanel, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createDetailLabel(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(Color.WHITE);

        JLabel labelText = new JLabel(label);
        labelText.setFont(LuxuryTheme.LABEL_FONT);
        labelText.setForeground(LuxuryTheme.CHAMPAGNE.darker());
        panel.add(labelText, BorderLayout.WEST);

        JLabel valueText = new JLabel(value);
        valueText.setFont(LuxuryTheme.BODY_FONT);
        valueText.setForeground(LuxuryTheme.TEXT_DARK);
        panel.add(valueText, BorderLayout.EAST);

        return panel;
    }

    private String truncate(String text, int maxLength) {
        if (text.length() <= maxLength)
            return text;
        return text.substring(0, maxLength) + "...";
    }

    private void bookRoom(Room room) {
        new BookingDialog((Frame) SwingUtilities.getWindowAncestor(this), currentCustomer, room);
        loadRooms(); // Refresh after booking
    }
}
