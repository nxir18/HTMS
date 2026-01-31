package gui.guest;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;
import guest.service.GuestBookingService;
import common.model.Customer;
import common.filehandler.TransactionFileHandler;
import java.util.List;

/**
 * CustomerLoginDialog - Luxury styled guest login
 */
public class CustomerLoginDialog extends JDialog {

    private GuestBookingService bookingService;
    private JFrame parent;
    private JTextField emailField;

    public CustomerLoginDialog(JFrame parent) {
        super(parent, "Guest Login", true);
        this.parent = parent;
        this.bookingService = new GuestBookingService();

        setSize(450, 300);
        setLocationRelativeTo(parent);
        setResizable(false);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Title
        JLabel titleLabel = LuxuryTheme.createTitleLabel("Guest Login");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Center panel
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 10, 15, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Email label
        JLabel emailLabel = LuxuryTheme.createStyledLabel("Email Address:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        centerPanel.add(emailLabel, gbc);

        // Email field
        emailField = LuxuryTheme.createStyledTextField();
        emailField.setPreferredSize(new Dimension(300, 35));
        emailField.addActionListener(e -> login());
        gbc.gridy = 1;
        centerPanel.add(emailField, gbc);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setBackground(Color.WHITE);

        JButton loginButton = LuxuryTheme.createLuxuryButton("Login");
        loginButton.addActionListener(e -> login());
        buttonPanel.add(loginButton);

        JButton cancelButton = LuxuryTheme.createSecondaryButton("Cancel");
        cancelButton.addActionListener(e -> dispose());
        buttonPanel.add(cancelButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private void login() {
        String email = emailField.getText().trim();

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter your email address.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Find customer by email
        List<Customer> customers = TransactionFileHandler.loadCustomers();
        Customer found = null;
        for (Customer customer : customers) {
            if (customer.getEmail().equalsIgnoreCase(email)) {
                found = customer;
                break;
            }
        }

        if (found != null) {
            GuestWelcomeFrame.setCurrentCustomer(found);
            dispose();
            parent.dispose();
            new GuestDashboardFrame();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Email not found. Please register as a new guest.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            emailField.setText("");
        }
    }
}
