package gui.admin;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;
import common.model.Room;
import admin.service.AdminService;

/**
 * RoomDialog - Dialog for adding/editing rooms
 */
public class RoomDialog extends JDialog {

    private AdminService adminService;
    private Room room;
    private boolean confirmed = false;

    private JTextField roomNumberField;
    private JComboBox<String> roomTypeCombo;
    private JTextField priceField;
    private JSpinner floorSpinner;
    private JSpinner occupancySpinner;
    private JTextField amenitiesField;
    private JCheckBox availableCheck;

    public RoomDialog(Frame parent, Room room) {
        super(parent, room == null ? "Add New Suite" : "Edit Suite", true);
        this.adminService = new AdminService();
        this.room = room;

        setSize(500, 550);
        setLocationRelativeTo(parent);
        setResizable(false);

        initComponents();
        if (room != null) {
            populateFields();
        }

        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Title
        JLabel titleLabel = LuxuryTheme.createTitleLabel(room == null ? "Add New Suite" : "Edit Suite");
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Room Number
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(LuxuryTheme.createStyledLabel("Room Number:"), gbc);

        roomNumberField = LuxuryTheme.createStyledTextField();
        gbc.gridx = 1;
        formPanel.add(roomNumberField, gbc);
        row++;

        // Room Type
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Suite Type:"), gbc);

        String[] types = { "Standard", "Deluxe", "Suite", "Presidential" };
        roomTypeCombo = new JComboBox<>(types);
        roomTypeCombo.setFont(LuxuryTheme.BODY_FONT);
        roomTypeCombo.setPreferredSize(new Dimension(250, 35));
        gbc.gridx = 1;
        formPanel.add(roomTypeCombo, gbc);
        row++;

        // Price
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Price per Night (₱):"), gbc);

        priceField = LuxuryTheme.createStyledTextField();
        gbc.gridx = 1;
        formPanel.add(priceField, gbc);
        row++;

        // Floor
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Floor:"), gbc);

        floorSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));
        floorSpinner.setFont(LuxuryTheme.BODY_FONT);
        floorSpinner.setPreferredSize(new Dimension(250, 35));
        gbc.gridx = 1;
        formPanel.add(floorSpinner, gbc);
        row++;

        // Max Occupancy
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Max Guests:"), gbc);

        occupancySpinner = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));
        occupancySpinner.setFont(LuxuryTheme.BODY_FONT);
        occupancySpinner.setPreferredSize(new Dimension(250, 35));
        gbc.gridx = 1;
        formPanel.add(occupancySpinner, gbc);
        row++;

        // Amenities
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Amenities (comma separated):"), gbc);

        amenitiesField = LuxuryTheme.createStyledTextField();
        gbc.gridx = 1;
        formPanel.add(amenitiesField, gbc);
        row++;

        // Available checkbox
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        availableCheck = new JCheckBox("Available for booking");
        availableCheck.setFont(LuxuryTheme.LABEL_FONT);
        availableCheck.setBackground(Color.WHITE);
        availableCheck.setSelected(true);
        formPanel.add(availableCheck, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton saveButton = LuxuryTheme.createLuxuryButton(room == null ? "Add Suite" : "Save Changes");
        saveButton.addActionListener(e -> save());
        buttonPanel.add(saveButton);

        JButton cancelButton = LuxuryTheme.createSecondaryButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void populateFields() {
        roomNumberField.setText(room.getRoomNumber());
        roomTypeCombo.setSelectedItem(room.getRoomType());
        priceField.setText(String.valueOf(room.getPricePerNight()));
        floorSpinner.setValue(room.getFloor());
        occupancySpinner.setValue(room.getMaxOccupancy());
        amenitiesField.setText(room.getAmenities());
        availableCheck.setSelected(room.isAvailable());
    }

    private void save() {
        try {
            String roomNumber = roomNumberField.getText().trim();
            String roomType = (String) roomTypeCombo.getSelectedItem();
            double price = Double.parseDouble(priceField.getText().trim());
            int floor = (int) floorSpinner.getValue();
            int occupancy = (int) occupancySpinner.getValue();
            String amenities = amenitiesField.getText().trim();
            boolean available = availableCheck.isSelected();

            if (roomNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Room number is required.", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (room == null) {
                // Add new room
                adminService.addRoom(roomNumber, roomType, price, floor, occupancy, amenities);
            } else {
                // Edit existing room
                adminService.editRoom(room.getRoomId(), roomNumber, roomType, price, floor, occupancy, available,
                        amenities);
            }

            confirmed = true;
            dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid price. Please enter a valid number.", "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public boolean isConfirmed() {
        return confirmed;
    }
}
