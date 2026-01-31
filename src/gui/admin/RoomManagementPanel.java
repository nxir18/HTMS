package gui.admin;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import gui.LuxuryTheme;
import common.model.Room;
import common.filehandler.TransactionFileHandler;
import admin.service.AdminService;

/**
 * RoomManagementPanel - Admin panel for managing rooms
 */
public class RoomManagementPanel extends JPanel {

    private AdminService adminService;
    private JTable roomTable;
    private DefaultTableModel tableModel;

    public RoomManagementPanel() {
        adminService = new AdminService();
        setLayout(new BorderLayout(20, 20));
        setBackground(LuxuryTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initComponents();
        loadRooms();
    }

    private void initComponents() {
        // Top panel with title and add button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(LuxuryTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("Suite Management");
        titleLabel.setFont(LuxuryTheme.SUBHEADER_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton addButton = LuxuryTheme.createLuxuryButton("+ Add New Suite");
        addButton.addActionListener(e -> addRoom());
        topPanel.add(addButton, BorderLayout.EAST);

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

        // Table model
        String[] columns = { "Room ID", "Room Number", "Type", "Price/Night", "Floor", "Max Guests", "Status" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        roomTable = new JTable(tableModel);
        roomTable.setFont(LuxuryTheme.BODY_FONT);
        roomTable.setRowHeight(30);
        roomTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        roomTable.setSelectionBackground(LuxuryTheme.CHAMPAGNE);
        roomTable.setSelectionForeground(LuxuryTheme.TEXT_DARK);
        roomTable.setGridColor(LuxuryTheme.BORDER_LIGHT);

        // Header styling
        JTableHeader header = roomTable.getTableHeader();
        header.setFont(LuxuryTheme.LABEL_FONT);
        header.setBackground(LuxuryTheme.DEEP_GOLD);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));

        // Alternating row colors
        roomTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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

        JScrollPane scrollPane = new JScrollPane(roomTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(LuxuryTheme.BORDER_LIGHT, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(LuxuryTheme.BACKGROUND);

        JButton editButton = LuxuryTheme.createLuxuryButton("Edit Suite");
        editButton.addActionListener(e -> editRoom());
        panel.add(editButton);

        JButton deleteButton = LuxuryTheme.createSecondaryButton("Delete Suite");
        deleteButton.setForeground(LuxuryTheme.ERROR);
        deleteButton.setBorder(BorderFactory.createLineBorder(LuxuryTheme.ERROR, 2));
        deleteButton.addActionListener(e -> deleteRoom());
        panel.add(deleteButton);

        JButton refreshButton = LuxuryTheme.createSecondaryButton("Refresh");
        refreshButton.addActionListener(e -> loadRooms());
        panel.add(refreshButton);

        return panel;
    }

    private void loadRooms() {
        tableModel.setRowCount(0); // Clear table

        List<Room> rooms = TransactionFileHandler.loadRooms();
        for (Room room : rooms) {
            String status = room.isAvailable() ? "Available" : "Occupied";
            tableModel.addRow(new Object[] {
                    room.getRoomId(),
                    room.getRoomNumber(),
                    room.getRoomType(),
                    String.format("₱%,.2f", room.getPricePerNight()),
                    room.getFloor(),
                    room.getMaxOccupancy(),
                    status
            });
        }
    }

    private void addRoom() {
        RoomDialog dialog = new RoomDialog((Frame) SwingUtilities.getWindowAncestor(this), null);
        if (dialog.isConfirmed()) {
            loadRooms();
        }
    }

    private void editRoom() {
        int selectedRow = roomTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a suite to edit.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String roomId = (String) tableModel.getValueAt(selectedRow, 0);
        Room room = findRoomById(roomId);

        if (room != null) {
            RoomDialog dialog = new RoomDialog((Frame) SwingUtilities.getWindowAncestor(this), room);
            if (dialog.isConfirmed()) {
                loadRooms();
            }
        }
    }

    private void deleteRoom() {
        int selectedRow = roomTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a suite to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String roomId = (String) tableModel.getValueAt(selectedRow, 0);
        String roomNumber = (String) tableModel.getValueAt(selectedRow, 1);

        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete Suite " + roomNumber + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            adminService.deleteRoom(roomId);
            loadRooms();
            JOptionPane.showMessageDialog(this,
                    "Suite deleted successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private Room findRoomById(String roomId) {
        List<Room> rooms = TransactionFileHandler.loadRooms();
        for (Room room : rooms) {
            if (room.getRoomId().equals(roomId)) {
                return room;
            }
        }
        return null;
    }
}
