package gui.admin;

import javax.swing.*;
import java.awt.*;
import gui.LuxuryTheme;
import gui.MainFrame;

/**
 * AdminDashboardFrame - Main admin interface with tabs
 */
public class AdminDashboardFrame extends JFrame {

    private JTabbedPane tabbedPane;

    public AdminDashboardFrame() {
        setTitle("Administrator Control Panel - Luxury Suite Hotel");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        setVisible(true);
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(LuxuryTheme.BACKGROUND);

        // Top panel with title and logout
        JPanel topPanel = createTopPanel();
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(LuxuryTheme.TITLE_FONT);
        tabbedPane.setBackground(Color.WHITE);

        // Add tabs
        tabbedPane.addTab("📊 Dashboard", createDashboardPanel());
        tabbedPane.addTab("🏨 Room Management", new RoomManagementPanel());
        tabbedPane.addTab("👥 Customers", new CustomerPanel());
        tabbedPane.addTab("📅 Bookings", new BookingPanel());
        tabbedPane.addTab("📈 Reports", new ReportsPanel());

        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(LuxuryTheme.DEEP_GOLD);
        panel.setPreferredSize(new Dimension(1200, 70));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        // Title
        JLabel titleLabel = new JLabel("Administrator Control Panel");
        titleLabel.setFont(new Font("Georgia", Font.BOLD, 26));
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

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(LuxuryTheme.BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        // Statistics cards panel
        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        statsPanel.setBackground(LuxuryTheme.BACKGROUND);

        // Sample statistics (will be dynamic later)
        statsPanel.add(createStatCard("Total Rooms", "13", "🏨"));
        statsPanel.add(createStatCard("Available", "10", "✓"));
        statsPanel.add(createStatCard("Bookings", "8", "📅"));
        statsPanel.add(createStatCard("Revenue", "₱125,000", "💰"));

        panel.add(statsPanel, BorderLayout.NORTH);

        // Welcome message
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(LuxuryTheme.BACKGROUND);
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JLabel welcomeLabel = new JLabel("<html><center>" +
                "<h2 style='color: #B8860B;'>Welcome to the Admin Dashboard</h2>" +
                "<p style='color: #666;'>Use the tabs above to manage rooms, customers, bookings, and view reports.</p>"
                +
                "</center></html>");
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        welcomePanel.add(welcomeLabel);

        panel.add(welcomePanel, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createStatCard(String label, String value, String icon) {
        JPanel card = LuxuryTheme.createCardPanel();
        card.setLayout(new BorderLayout(10, 10));
        card.setPreferredSize(new Dimension(200, 120));

        // Icon
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Serif", Font.PLAIN, 36));
        card.add(iconLabel, BorderLayout.NORTH);

        // Value
        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(LuxuryTheme.DEEP_GOLD);
        card.add(valueLabel, BorderLayout.CENTER);

        // Label
        JLabel textLabel = new JLabel(label, SwingConstants.CENTER);
        textLabel.setFont(LuxuryTheme.LABEL_FONT);
        textLabel.setForeground(LuxuryTheme.TEXT_MEDIUM);
        card.add(textLabel, BorderLayout.SOUTH);

        return card;
    }

    private void logout() {
        int result = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to logout?",
                "Confirm Logout",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.YES_OPTION) {
            dispose();
            new MainFrame();
        }
    }
}
