package gui;

import javax.swing.*;
import java.awt.*;
import gui.admin.AdminLoginDialog;
import gui.guest.GuestWelcomeFrame;

/**
 * MainFrame - Luxury Hotel Application Main Window
 */
public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Luxury Suite Hotel & Resort");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Apply luxury theme
        LuxuryTheme.applyTheme();

        // Set icon (optional - can add later)
        // setIconImage(new ImageIcon("path/to/icon.png").getImage());

        // Create main panel
        initComponents();

        setVisible(true);
    }

    private void initComponents() {
        // Main panel with background
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LuxuryTheme.CREAM);

        // Header panel
        JPanel headerPanel = createHeaderPanel();
        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Center content panel
        JPanel centerPanel = createCenterPanel();
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Footer panel
        JPanel footerPanel = createFooterPanel();
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(LuxuryTheme.DEEP_GOLD);
        panel.setPreferredSize(new Dimension(900, 100));
        panel.setLayout(new BorderLayout());

        // Hotel name
        JLabel titleLabel = new JLabel("LUXURY SUITE");
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 36));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitleLabel = new JLabel("HOTEL & RESORT");
        subtitleLabel.setFont(new Font("Georgia", Font.PLAIN, 20));
        subtitleLabel.setForeground(LuxuryTheme.LIGHT_GOLD);
        subtitleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setBackground(LuxuryTheme.DEEP_GOLD);
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        panel.add(titlePanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(LuxuryTheme.CREAM);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Welcome message
        JLabel welcomeLabel = new JLabel("◆ Where Luxury Meets Excellence ◆");
        welcomeLabel.setFont(new Font("Georgia", Font.ITALIC, 18));
        welcomeLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(welcomeLabel, gbc);

        // Spacing
        gbc.gridy = 1;
        gbc.insets = new Insets(30, 10, 30, 10);
        panel.add(Box.createVerticalStrut(20), gbc);

        // Admin button
        JButton adminButton = LuxuryTheme.createLuxuryButton("Administrator Login");
        adminButton.setPreferredSize(new Dimension(250, 50));
        adminButton.setFont(new Font("Arial", Font.BOLD, 16));
        adminButton.addActionListener(e -> openAdminLogin());
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 10, 10);
        panel.add(adminButton, gbc);

        // Guest button
        JButton guestButton = LuxuryTheme.createLuxuryButton("Guest Services");
        guestButton.setPreferredSize(new Dimension(250, 50));
        guestButton.setFont(new Font("Arial", Font.BOLD, 16));
        guestButton.addActionListener(e -> openGuestPortal());
        gbc.gridx = 1;
        panel.add(guestButton, gbc);

        return panel;
    }

    private JPanel createFooterPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(LuxuryTheme.DEEP_GOLD);
        panel.setPreferredSize(new Dimension(900, 50));

        JLabel footerLabel = new JLabel("© 2026 Luxury Suite Hotel & Resort. All Rights Reserved.");
        footerLabel.setFont(LuxuryTheme.SMALL_FONT);
        footerLabel.setForeground(Color.WHITE);
        panel.add(footerLabel);

        return panel;
    }

    private void openAdminLogin() {
        new AdminLoginDialog(this);
    }

    private void openGuestPortal() {
        new GuestWelcomeFrame();
        this.setVisible(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}
