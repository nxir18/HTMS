package gui.guest;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;
import guest.service.GuestBookingService;
import common.model.Customer;
import common.filehandler.TransactionFileHandler;

/**
 * CustomerRegistrationDialog - Guest registration form
 */
public class CustomerRegistrationDialog extends JDialog {

    private GuestBookingService bookingService;
    private JFrame parent;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JTextField addressField;

    public CustomerRegistrationDialog(JFrame parent) {
        super(parent, "New Guest Registration", true);
        this.parent = parent;
        this.bookingService = new GuestBookingService();

        setSize(500, 500);
        setLocationRelativeTo(parent);
        setResizable(false);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));

        // Title
        JLabel titleLabel = LuxuryTheme.createTitleLabel("Distinguished Guest Registration");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        // Name
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Full Name:"), gbc);

        nameField = LuxuryTheme.createStyledTextField();
        nameField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        row++;

        // Email
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Email Address:"), gbc);

        emailField = LuxuryTheme.createStyledTextField();
        emailField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);
        row++;

        // Phone
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Phone Number:"), gbc);

        phoneField = LuxuryTheme.createStyledTextField();
        phoneField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);
        row++;

        // Address
        gbc.gridx = 0;
        gbc.gridy = row;
        formPanel.add(LuxuryTheme.createStyledLabel("Address:"), gbc);

        addressField = LuxuryTheme.createStyledTextField();
        addressField.setPreferredSize(new Dimension(300, 35));
        gbc.gridx = 1;
        formPanel.add(addressField, gbc);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton registerButton = LuxuryTheme.createLuxuryButton("Register");
        registerButton.addActionListener(e -> register());
        buttonPanel.add(registerButton);

        JButton cancelButton = LuxuryTheme.createSecondaryButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void register() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String address = addressField.getText().trim();

        // Validation
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All fields are required.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a valid email address.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Register customer
        String customerId = bookingService.registerCustomer(name, email, phone, address);

        if (customerId != null) {
            // Find the newly created customer
            Customer customer = TransactionFileHandler.loadCustomers().stream()
                    .filter(c -> c.getCustomerId().equals(customerId))
                    .findFirst()
                    .orElse(null);

            if (customer != null) {
                GuestWelcomeFrame.setCurrentCustomer(customer);

                JOptionPane.showMessageDialog(this,
                        "Welcome to our distinguished family of guests!\nYour Guest ID: " + customerId,
                        "Registration Successful",
                        JOptionPane.INFORMATION_MESSAGE);

                dispose();
                parent.dispose();
                new GuestDashboardFrame();
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Registration failed. Please try again.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
