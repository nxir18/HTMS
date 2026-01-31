package gui.guest;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;
import gui.MainFrame;
import common.model.Customer;

/**
 * GuestDashboardFrame - Main guest dashboard with tabs
 */
public class GuestDashboardFrame extends JFrame {

    private Customer currentCustomer;
    private JTabbedPane tabbedPane;

    public GuestDashboardFrame() {
        this.currentCustomer = GuestWelcomeFrame.getCurrentCustomer();

        setTitle("Guest Portal - Luxury Suite Hotel");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LuxuryTheme.BACKGROUND);

        // Top panel
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(LuxuryTheme.TITLE_FONT);
        tabbedPane.setBackground(Color.WHITE);

        // Add tabs
        tabbedPane.addTab("🛏 Browse Suites", new RoomBrowserPanel(currentCustomer));
        tabbedPane.addTab("📅 My Reservations", new MyBookingsPanel(currentCustomer));

        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(LuxuryTheme.DEEP_GOLD);
        panel.setPreferredSize(new Dimension(1200, 70));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // Title with customer name
        JLabel titleLabel = new JLabel("Welcome, " + currentCustomer.getName());
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel, BorderLayout.WEST);

        // Logout button
        JButton logoutButton = new JButton("Logout");
        logoutButton.setFont(LuxuryTheme.BUTTON_FONT);
        logoutButton.setBackground(Color.WHITE);
        logoutButton.setForeground(LuxuryTheme.DEEP_GOLD);
        logoutButton.setFocusPainted(false);
        logoutButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        logoutButton.addActionListener(e -> logout());
        panel.add(logoutButton, BorderLayout.EAST);

        return panel;
    }

    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            GuestWelcomeFrame.setCurrentCustomer(null);
            dispose();
            new MainFrame();
        }
    }
}
