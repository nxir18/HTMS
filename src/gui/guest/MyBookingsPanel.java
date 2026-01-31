package gui.guest;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import gui.LuxuryTheme;
import common.model.Booking;
import common.model.Customer;
import common.filehandler.TransactionFileHandler;
import guest.service.GuestBookingService;

/**
 * MyBookingsPanel - Display customer's bookings
 */
public class MyBookingsPanel extends JPanel {

    private Customer currentCustomer;
    private GuestBookingService bookingService;
    private JTable bookingTable;
    private DefaultTableModel tableModel;

    public MyBookingsPanel(Customer customer) {
        this.currentCustomer = customer;
        this.bookingService = new GuestBookingService();

        setLayout(new BorderLayout(20, 20));
        setBackground(LuxuryTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initComponents();
        loadBookings();
    }

    private void initComponents() {
        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(LuxuryTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("My Reservations");
        titleLabel.setFont(LuxuryTheme.SUBHEADER_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton refreshButton = LuxuryTheme.createSecondaryButton("Refresh");
        refreshButton.addActionListener(e -> loadBookings());
        topPanel.add(refreshButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private JPanel createTablePanel() {
        JPanel panel = LuxuryTheme.createCardPanel();
        panel.setLayout(new BorderLayout());

        String[] columns = { "Reservation ID", "Suite", "Check-In", "Check-Out", "Nights", "Total", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingTable = new JTable(tableModel);
        bookingTable.setFont(LuxuryTheme.BODY_FONT);
        bookingTable.setRowHeight(30);
        bookingTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookingTable.setSelectionBackground(LuxuryTheme.CHAMPAGNE);
        bookingTable.setGridColor(LuxuryTheme.BORDER_LIGHT);

        // Header styling
        JTableHeader header = bookingTable.getTableHeader();
        header.setFont(LuxuryTheme.LABEL_FONT);
        header.setBackground(LuxuryTheme.DEEP_GOLD);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));

        // Alternating rows
        bookingTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : LuxuryTheme.LIGHT_CREAM);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(bookingTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(LuxuryTheme.BORDER_LIGHT, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(LuxuryTheme.BACKGROUND);

        JButton cancelButton = LuxuryTheme.createSecondaryButton("Cancel Reservation");
        cancelButton.setForeground(LuxuryTheme.ERROR);
        cancelButton.setBorder(BorderFactory.createLineBorder(LuxuryTheme.ERROR, 2));
        cancelButton.addActionListener(e -> cancelBooking());
        panel.add(cancelButton);

        return panel;
    }

    private void loadBookings() {
        tableModel.setRowCount(0);

        List<Booking> bookings = TransactionFileHandler.loadBookings();
        for (Booking booking : bookings) {
            if (booking.getCustomerId().equals(currentCustomer.getCustomerId())) {
                tableModel.addRow(new Object[] {
                        booking.getBookingId(),
                        booking.getRoomId(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate(),
                        booking.getNumberOfNights(),
                        String.format("₱%,.2f", booking.getTotalAmount()),
                        booking.getBookingStatus()
                });
            }
        }

        if (tableModel.getRowCount() == 0) {
            // Show empty message
            tableModel.addRow(new Object[] { "No reservations found", "", "", "", "", "", "" });
        }
    }

    private void cancelBooking() {
        int selectedRow = bookingTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a reservation to cancel.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String bookingId = (String) tableModel.getValueAt(selectedRow, 0);
        String status = (String) tableModel.getValueAt(selectedRow, 6);

        if (status.equalsIgnoreCase("Cancelled")) {
            JOptionPane.showMessageDialog(this,
                    "This reservation is already cancelled.",
                    "Already Cancelled",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to cancel this reservation?",
                "Confirm Cancellation",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            boolean success = bookingService.cancelBooking(bookingId, currentCustomer.getCustomerId());
            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Your reservation has been cancelled successfully.",
                        "Cancellation Successful",
                        JOptionPane.INFORMATION_MESSAGE);
                loadBookings();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Failed to cancel reservation. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
