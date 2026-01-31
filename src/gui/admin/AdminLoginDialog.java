package gui.admin;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;

/**
 * AdminLoginDialog - Luxury styled admin login
 */
public class AdminLoginDialog extends JDialog {

    private static final String ADMIN_PASSWORD = "admin123";
    private JPasswordField passwordField;
    private JFrame parent;

    public AdminLoginDialog(JFrame parent) {
        super(parent, "Administrator Login", true);
        this.parent = parent;

        setSize(400, 250);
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
        JLabel titleLabel = LuxuryTheme.createTitleLabel("Administrator Access");
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        // Center panel with password field
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Password label
        JLabel passwordLabel = LuxuryTheme.createStyledLabel("Password:");
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        centerPanel.add(passwordLabel, gbc);

        // Password field
        passwordField = LuxuryTheme.createStyledPasswordField();
        passwordField.addActionListener(e -> login());
        gbc.gridy = 1;
        centerPanel.add(passwordField, gbc);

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
        String password = new String(passwordField.getPassword());

        if (password.equals(ADMIN_PASSWORD)) {
            dispose();
            new AdminDashboardFrame();
            parent.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid password. Please try again.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocus();
        }
    }
}
