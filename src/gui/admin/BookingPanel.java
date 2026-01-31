package gui.admin;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import gui.LuxuryTheme;
import common.model.Booking;
import common.filehandler.TransactionFileHandler;

/**
 * BookingPanel - Display and manage bookings
 */
public class BookingPanel extends JPanel {

    private JTable bookingTable;
    private DefaultTableModel tableModel;
    private JComboBox<String> statusFilter;

    public BookingPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(LuxuryTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initComponents();
        loadBookings("All");
    }

    private void initComponents() {
        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(LuxuryTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("Reservations");
        titleLabel.setFont(LuxuryTheme.SUBHEADER_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        topPanel.add(titleLabel, BorderLayout.WEST);

        // Filter panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        filterPanel.setBackground(LuxuryTheme.BACKGROUND);

        filterPanel.add(LuxuryTheme.createStyledLabel("Filter by Status:"));

        String[] statuses = { "All", "Confirmed", "Cancelled", "Completed" };
        statusFilter = new JComboBox<>(statuses);
        statusFilter.setFont(LuxuryTheme.BODY_FONT);
        statusFilter.addActionListener(e -> loadBookings((String) statusFilter.getSelectedItem()));
        filterPanel.add(statusFilter);

        topPanel.add(filterPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }

    private JPanel createTablePanel() {
        JPanel panel = LuxuryTheme.createCardPanel();
        panel.setLayout(new BorderLayout());

        String[] columns = { "Booking ID", "Customer ID", "Room ID", "Check-In", "Check-Out", "Nights", "Total",
                "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookingTable = new JTable(tableModel);
        bookingTable.setFont(LuxuryTheme.BODY_FONT);
        bookingTable.setRowHeight(30);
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

    private void loadBookings(String status) {
        tableModel.setRowCount(0);

        List<Booking> bookings = TransactionFileHandler.loadBookings();
        for (Booking booking : bookings) {
            if (status.equals("All") || booking.getBookingStatus().equalsIgnoreCase(status)) {
                tableModel.addRow(new Object[] {
                        booking.getBookingId(),
                        booking.getCustomerId(),
                        booking.getRoomId(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate(),
                        booking.getNumberOfNights(),
                        String.format("₱%,.2f", booking.getTotalAmount()),
                        booking.getBookingStatus()
                });
            }
        }
    }
}
