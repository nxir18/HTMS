package gui.guest;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import gui.LuxuryTheme;
import common.model.Room;
import common.model.Customer;
import guest.service.GuestBookingService;
import common.utils.DateHelper;

/**
 * BookingDialog - Create a reservation
 */
public class BookingDialog extends JDialog {

    private GuestBookingService bookingService;
    private Customer customer;
    private Room room;
    private JTextField checkInField;
    private JTextField checkOutField;

    public BookingDialog(Frame parent, Customer customer, Room room) {
        super(parent, "Make a Reservation", true);
        this.bookingService = new GuestBookingService();
        this.customer = customer;
        this.room = room;

        setSize(560, 500);
        setLocationRelativeTo(parent);
        setResizable(false);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Title
        JLabel titleLabel = LuxuryTheme.createTitleLabel("Create Reservation");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Details panel
        JPanel detailsPanel = new JPanel(new BorderLayout(15, 15));
        detailsPanel.setBackground(Color.WHITE);

        // Room details
        JPanel roomPanel = LuxuryTheme.createCardPanel();
        roomPanel.setLayout(new GridLayout(5, 1, 5, 10));
        roomPanel.setBackground(LuxuryTheme.LIGHT_CREAM);

        roomPanel.add(createInfoLabel("Suite:", room.getRoomType() + " " + room.getRoomNumber()));
        roomPanel.add(createInfoLabel("Price per Night:", String.format("₱%,.2f", room.getPricePerNight())));
        roomPanel.add(createInfoLabel("Floor:", String.valueOf(room.getFloor())));
        roomPanel.add(createInfoLabel("Max Guests:", String.valueOf(room.getMaxOccupancy())));
        roomPanel.add(createInfoLabel("Amenities:", room.getAmenities()));

        detailsPanel.add(roomPanel, BorderLayout.NORTH);

        // Date panel
        JPanel datePanel = new JPanel(new GridBagLayout());
        datePanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Check-in date
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        datePanel.add(LuxuryTheme.createStyledLabel("Check-In Date (yyyy-mm-dd):"), gbc);

        checkInField = LuxuryTheme.createStyledTextField();
        checkInField.setText(LocalDate.now().plusDays(1).toString());
        checkInField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        datePanel.add(checkInField, gbc);

        // Check-out date
        gbc.gridx = 0;
        gbc.gridy = 1;
        datePanel.add(LuxuryTheme.createStyledLabel("Check-Out Date (yyyy-mm-dd):"), gbc);

        checkOutField = LuxuryTheme.createStyledTextField();
        checkOutField.setText(LocalDate.now().plusDays(3).toString());
        checkOutField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        datePanel.add(checkOutField, gbc);

        detailsPanel.add(datePanel, BorderLayout.CENTER);

        mainPanel.add(detailsPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton confirmButton = LuxuryTheme.createLuxuryButton("Confirm Reservation");
        confirmButton.addActionListener(e -> createBooking());
        buttonPanel.add(confirmButton);

        JButton cancelButton = LuxuryTheme.createSecondaryButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createInfoLabel(String label, String value) {
        JPanel panel = new JPanel(new BorderLayout(10, 0));
        panel.setBackground(LuxuryTheme.LIGHT_CREAM);

        JLabel labelText = new JLabel(label);
        labelText.setFont(LuxuryTheme.LABEL_FONT);
        labelText.setForeground(LuxuryTheme.TEXT_DARK);
        panel.add(labelText, BorderLayout.WEST);

        JLabel valueText = new JLabel(value);
        valueText.setFont(LuxuryTheme.BODY_FONT);
        valueText.setForeground(LuxuryTheme.DEEP_GOLD);
        panel.add(valueText, BorderLayout.EAST);

        return panel;
    }

    private void createBooking() {
        String checkIn = checkInField.getText().trim();
        String checkOut = checkOutField.getText().trim();

        try {
            // Validate dates
            LocalDate checkInDate = DateHelper.parseDate(checkIn);
            LocalDate checkOutDate = DateHelper.parseDate(checkOut);

            if (!DateHelper.isValidFutureDate(checkInDate)) {
                JOptionPane.showMessageDialog(this,
                        "Check-in date must be in the future.",
                        "Invalid Date",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!DateHelper.isValidDateRange(checkInDate, checkOutDate)) {
                JOptionPane.showMessageDialog(this,
                        "Check-out must be after check-in.",
                        "Invalid Date Range",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Calculate total
            long nights = DateHelper.daysBetween(checkInDate, checkOutDate);
            double total = nights * room.getPricePerNight();

            // Confirm booking
            int result = JOptionPane.showConfirmDialog(this,
                    String.format("Confirm reservation for %d nights?\nTotal: ₱%,.2f", nights, total),
                    "Confirm Reservation",
                    JOptionPane.YES_NO_OPTION);

            if (result == JOptionPane.YES_OPTION) {
                String bookingId = bookingService.createBooking(
                        customer.getCustomerId(),
                        room.getRoomId(),
                        checkIn,
                        checkOut);

                if (bookingId != null) {
                    JOptionPane.showMessageDialog(this,
                            "Your reservation has been confirmed!\n" +
                                    "Reservation ID: " + bookingId + "\n" +
                                    "Total Amount: " + String.format("₱%,.2f", total),
                            "Reservation Confirmed",
                            JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to create reservation. Please try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid date format. Please use yyyy-mm-dd format.",
                    "Format Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
