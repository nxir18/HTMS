package gui.admin;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import gui.LuxuryTheme;
import common.model.Customer;
import common.filehandler.TransactionFileHandler;

/**
 * CustomerPanel - Display all customers
 */
public class CustomerPanel extends JPanel {

    private JTable customerTable;
    private DefaultTableModel tableModel;

    public CustomerPanel() {
        setLayout(new BorderLayout(20, 20));
        setBackground(LuxuryTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        initComponents();
        loadCustomers();
    }

    private void initComponents() {
        // Top panel with title
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(LuxuryTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("Distinguished Guests");
        titleLabel.setFont(LuxuryTheme.SUBHEADER_FONT);
        titleLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        topPanel.add(titleLabel, BorderLayout.WEST);

        JButton refreshButton = LuxuryTheme.createSecondaryButton("Refresh");
        refreshButton.addActionListener(e -> loadCustomers());
        topPanel.add(refreshButton, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Table panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);
    }

    private JPanel createTablePanel() {
        JPanel panel = LuxuryTheme.createCardPanel();
        panel.setLayout(new BorderLayout());

        String[] columns = { "Customer ID", "Name", "Email", "Phone", "Address", "Registered" };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setFont(LuxuryTheme.BODY_FONT);
        customerTable.setRowHeight(30);
        customerTable.setSelectionBackground(LuxuryTheme.CHAMPAGNE);
        customerTable.setGridColor(LuxuryTheme.BORDER_LIGHT);

        // Header styling
        JTableHeader header = customerTable.getTableHeader();
        header.setFont(LuxuryTheme.LABEL_FONT);
        header.setBackground(LuxuryTheme.DEEP_GOLD);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 35));

        // Alternating rows
        customerTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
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

        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setBorder(BorderFactory.createLineBorder(LuxuryTheme.BORDER_LIGHT, 1));
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void loadCustomers() {
        tableModel.setRowCount(0);

        List<Customer> customers = TransactionFileHandler.loadCustomers();
        for (Customer customer : customers) {
            tableModel.addRow(new Object[] {
                    customer.getCustomerId(),
                    customer.getName(),
                    customer.getEmail(),
                    customer.getPhoneNumber(),
                    customer.getAddress(),
                    customer.getRegistrationDate()
            });
        }
    }
}
