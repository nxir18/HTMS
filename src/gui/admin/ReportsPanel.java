package gui.admin;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import gui.LuxuryTheme;
import common.model.Booking;
import common.model.Room;
import common.filehandler.TransactionFileHandler;
import admin.service.AdminService;

/**
 * ReportsPanel - Display statistics and reports
 */
public class ReportsPanel extends JPanel {

    private AdminService adminService;

    public ReportsPanel() {
        adminService = new AdminService();
        setLayout(new BorderLayout(20, 20));
        setBackground(LuxuryTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initComponents();
    }

    private void initComponents() {
        // Title
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(LuxuryTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("Executive Reports & Analytics");
        titleLabel.setFont(LuxuryTheme.SUBHEADER_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        topPanel.add(titleLabel, BorderLayout.WEST);

        add(topPanel, BorderLayout.NORTH);

        // Reports panel
        JPanel reportsPanel = new JPanel(new GridLayout(3, 1, 20, 20));
        reportsPanel.setBackground(LuxuryTheme.BACKGROUND);

        reportsPanel.add(createRevenuePanel());
        reportsPanel.add(createOccupancyPanel());
        reportsPanel.add(createRoomTypePanel());

        add(reportsPanel, BorderLayout.CENTER);
    }

    private JPanel createRevenuePanel() {
        JPanel panel = LuxuryTheme.createCardPanel();
        panel.setLayout(new BorderLayout(15, 15));

        JLabel titleLabel = new JLabel("💰 Total Revenue");
        titleLabel.setFont(LuxuryTheme.TITLE_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        panel.add(titleLabel, BorderLayout.NORTH);

        // Calculate revenue
        double revenue = calculateTotalRevenue();

        JLabel revenueLabel = new JLabel(String.format("₱%,.2f", revenue));
        revenueLabel.setFont(new Font("Arial", Font.BOLD, 36));
        revenueLabel.setForeground(LuxuryTheme.SUCCESS);
        revenueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(revenueLabel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createOccupancyPanel() {
        JPanel panel = LuxuryTheme.createCardPanel();
        panel.setLayout(new BorderLayout(15, 15));

        JLabel titleLabel = new JLabel("📊 Occupancy Statistics");
        titleLabel.setFont(LuxuryTheme.TITLE_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        panel.add(titleLabel, BorderLayout.NORTH);

        // Calculate occupancy
        List<Room> rooms = TransactionFileHandler.loadRooms();
        int total = rooms.size();
        int occupied = 0;
        for (Room room : rooms) {
            if (!room.isAvailable()) {
                occupied++;
            }
        }
        int available = total - occupied;
        double percentage = total > 0 ? (occupied * 100.0 / total) : 0;

        JPanel statsPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        statsPanel.setBackground(Color.WHITE);

        statsPanel.add(createStatLabel("Total Suites:", String.valueOf(total)));
        statsPanel.add(createStatLabel("Occupied:", String.valueOf(occupied)));
        statsPanel.add(createStatLabel("Available:", String.valueOf(available)));
        statsPanel.add(createStatLabel("Occupancy Rate:", String.format("%.1f%%", percentage)));

        panel.add(statsPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createRoomTypePanel() {
        JPanel panel = LuxuryTheme.createCardPanel();
        panel.setLayout(new BorderLayout(15, 15));

        JLabel titleLabel = new JLabel("🏨 Suite Type Distribution");
        titleLabel.setFont(LuxuryTheme.TITLE_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        panel.add(titleLabel, BorderLayout.NORTH);

        // Count room types
        List<Room> rooms = TransactionFileHandler.loadRooms();
        int standard = 0, deluxe = 0, suite = 0, presidential = 0;

        for (Room room : rooms) {
            String type = room.getRoomType().toLowerCase();
            if (type.contains("standard"))
                standard++;
            else if (type.contains("deluxe"))
                deluxe++;
            else if (type.contains("presidential"))
                presidential++;
            else
                suite++;
        }

        JPanel statsPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        statsPanel.setBackground(Color.WHITE);

        statsPanel.add(createStatLabel("Standard:", String.valueOf(standard)));
        statsPanel.add(createStatLabel("Deluxe:", String.valueOf(deluxe)));
        statsPanel.add(createStatLabel("Suite:", String.valueOf(suite)));
        statsPanel.add(createStatLabel("Presidential:", String.valueOf(presidential)));

        panel.add(statsPanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatLabel(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(Color.WHITE);

        JLabel labelText = new JLabel(label);
        labelText.setFont(LuxuryTheme.LABEL_FONT);
        labelText.setForeground(LuxuryTheme.TEXT_DARK);
        panel.add(labelText, BorderLayout.WEST);

        JLabel valueText = new JLabel(value);
        valueText.setFont(new Font("Arial", Font.BOLD, 16));
        valueText.setForeground(LuxuryTheme.DEEP_GOLD);
        panel.add(valueText, BorderLayout.EAST);

        return panel;
    }

    private double calculateTotalRevenue() {
        double total = 0.0;
        List<Booking> bookings = TransactionFileHandler.loadBookings();
        for (Booking booking : bookings) {
            if (!booking.getBookingStatus().equalsIgnoreCase("Cancelled")) {
                total += booking.getTotalAmount();
            }
        }
        return total;
    }
}
