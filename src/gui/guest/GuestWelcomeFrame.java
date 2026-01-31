package gui.guest;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;
import gui.MainFrame;
import common.model.Customer;
import common.filehandler.TransactionFileHandler;

/**
 * GuestWelcomeFrame - Guest portal welcome screen
 */
public class GuestWelcomeFrame extends JFrame {

    private static Customer currentCustomer;

    public GuestWelcomeFrame() {
        setTitle("Guest Services - Luxury Suite Hotel");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LuxuryTheme.CREAM);

        // Header
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center
        JPanel centerPanel = createCenterPanel();
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Footer
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(LuxuryTheme.DEEP_GOLD);
        panel.setPreferredSize(new Dimension(900, 80));

        JLabel titleLabel = new JLabel("Guest Services");
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 30));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel);

        return panel;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LuxuryTheme.CREAM);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.gridx = 0;

        // Welcome message
        JLabel welcomeLabel = new JLabel("◆ Welcome to Our Luxury Resort ◆");
        welcomeLabel.setFont(new Font("Georgia", Font.ITALIC, 20));
        welcomeLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        gbc.gridy = 0;
        panel.add(welcomeLabel, gbc);

        // Register button
        JButton registerButton = LuxuryTheme.createLuxuryButton("Register as New Guest");
        registerButton.setPreferredSize(new Dimension(280, 50));
        registerButton.setFont(new Font("Arial", Font.BOLD, 16));
        registerButton.addActionListener(e -> openRegistration());
        gbc.gridy = 1;
        gbc.insets = new Insets(30, 15, 15, 15);
        panel.add(registerButton, gbc);

        // Login button
        JButton loginButton = LuxuryTheme.createLuxuryButton("Login (Existing Guest)");
        loginButton.setPreferredSize(new Dimension(280, 50));
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.addActionListener(e -> openLogin());
        gbc.gridy = 2;
        gbc.insets = new Insets(15, 15, 15, 15);
        panel.add(loginButton, gbc);

        // Back button
        JButton backButton = LuxuryTheme.createSecondaryButton("Return to Main");
        backButton.setPreferredSize(new Dimension(280, 45));
        backButton.addActionListener(e -> returnToMain());
        gbc.gridy = 3;
        gbc.insets = new Insets(30, 15, 15, 15);
        panel.add(backButton, gbc);

        return panel;
    }

    private JPanel createFooterPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(LuxuryTheme.DEEP_GOLD);
        panel.setPreferredSize(new Dimension(900, 50));

        JLabel footerLabel = new JLabel("© 2026 Luxury Suite Hotel & Resort");
        footerLabel.setFont(LuxuryTheme.SMALL_FONT);
        footerLabel.setForeground(Color.WHITE);
        panel.add(footerLabel);

        return panel;
    }

    private void openRegistration() {
        new CustomerRegistrationDialog(this);
    }

    private void openLogin() {
        new CustomerLoginDialog(this);
    }

    private void returnToMain() {
        dispose();
        new MainFrame();
    }

    public static void setCurrentCustomer(Customer customer) {
        currentCustomer = customer;
    }

    public static Customer getCurrentCustomer() {
        return currentCustomer;
    }
}
