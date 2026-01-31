package gui;

import javax.swing.*;
import java.awt.*;

/**
 * LuxuryTheme - 5-Star Hotel Color Scheme and Styling
 * Inspired by Okada Manila and Conrad Hotel
 */
public class LuxuryTheme {

    // ==================== LUXURY COLOR PALETTE ====================
    // Gold Colors
    public static final Color GOLD = new Color(212, 175, 55); // Primary luxury gold
    public static final Color DEEP_GOLD = new Color(184, 134, 11); // Rich gold accent
    public static final Color LIGHT_GOLD = new Color(238, 213, 120); // Light gold highlight

    // Champagne & Cream
    public static final Color CHAMPAGNE = new Color(247, 231, 206); // Soft champagne
    public static final Color CREAM = new Color(255, 253, 208); // Elegant cream
    public static final Color LIGHT_CREAM = new Color(255, 255, 240); // Very light cream

    // VIP & Accent Colors
    public static final Color VIP_RED = new Color(220, 20, 60); // VIP crimson
    public static final Color DARK_RED = new Color(139, 0, 0); // Deep red

    // Neutrals
    public static final Color TEXT_DARK = new Color(51, 51, 51); // Dark text
    public static final Color TEXT_MEDIUM = new Color(102, 102, 102); // Medium gray text
    public static final Color BACKGROUND = new Color(250, 250, 250); // Light background
    public static final Color WHITE = Color.WHITE;
    public static final Color BORDER_LIGHT = new Color(220, 220, 220); // Light border

    // Success/Error Colors
    public static final Color SUCCESS = new Color(46, 125, 50); // Success green
    public static final Color ERROR = new Color(211, 47, 47); // Error red
    public static final Color WARNING = new Color(245, 124, 0); // Warning orange

    // ==================== FONTS ====================
    public static final Font HEADER_FONT = new Font("Georgia", Font.BOLD, 28);
    public static final Font SUBHEADER_FONT = new Font("Georgia", Font.BOLD, 20);
    public static final Font TITLE_FONT = new Font("Georgia", Font.PLAIN, 18);
    public static final Font BODY_FONT = new Font("Arial", Font.PLAIN, 14);
    public static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 13);
    public static final Font SMALL_FONT = new Font("Arial", Font.PLAIN, 12);
    public static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 14);

    // ==================== SPACING & DIMENSIONS ====================
    public static final int PADDING_SMALL = 8;
    public static final int PADDING_MEDIUM = 15;
    public static final int PADDING_LARGE = 25;
    public static final int BORDER_RADIUS = 8;
    public static final int BUTTON_HEIGHT = 40;
    public static final int INPUT_HEIGHT = 35;

    // ==================== STYLING METHODS ====================

    /**
     * Create a luxury styled button with gold gradient
     */
    public static JButton createLuxuryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(WHITE);
        button.setBackground(DEEP_GOLD);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, BUTTON_HEIGHT));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(GOLD);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(DEEP_GOLD);
            }
        });

        return button;
    }

    /**
     * Create a secondary button (outline style)
     */
    public static JButton createSecondaryButton(String text) {
        JButton button = new JButton(text);
        button.setFont(BUTTON_FONT);
        button.setForeground(DEEP_GOLD);
        button.setBackground(WHITE);
        button.setBorder(BorderFactory.createLineBorder(DEEP_GOLD, 2));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, BUTTON_HEIGHT));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(CHAMPAGNE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(WHITE);
            }
        });

        return button;
    }

    /**
     * Create a styled text field
     */
    public static JTextField createStyledTextField() {
        JTextField textField = new JTextField();
        textField.setFont(BODY_FONT);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        textField.setPreferredSize(new Dimension(250, INPUT_HEIGHT));
        return textField;
    }

    /**
     * Create a styled password field
     */
    public static JPasswordField createStyledPasswordField() {
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(BODY_FONT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        passwordField.setPreferredSize(new Dimension(250, INPUT_HEIGHT));
        return passwordField;
    }

    /**
     * Create a styled label
     */
    public static JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(TEXT_DARK);
        return label;
    }

    /**
     * Create a title label (larger, gold)
     */
    public static JLabel createTitleLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(HEADER_FONT);
        label.setForeground(DEEP_GOLD);
        return label;
    }

    /**
     * Create a luxury panel with padding
     */
    public static JPanel createStyledPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(PADDING_MEDIUM, PADDING_MEDIUM,
                PADDING_MEDIUM, PADDING_MEDIUM));
        return panel;
    }

    /**
     * Create a card panel with shadow effect
     */
    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(PADDING_MEDIUM, PADDING_MEDIUM,
                        PADDING_MEDIUM, PADDING_MEDIUM)));
        return panel;
    }

    /**
     * Apply luxury theme to the application
     */
    public static void applyTheme() {
        try {
            // Set look and feel
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Customize UI defaults
            UIManager.put("Panel.background", BACKGROUND);
            UIManager.put("Label.foreground", TEXT_DARK);
            UIManager.put("Button.background", DEEP_GOLD);
            UIManager.put("Button.foreground", WHITE);
            UIManager.put("TextField.background", WHITE);
            UIManager.put("TextField.foreground", TEXT_DARK);
            UIManager.put("Table.background", WHITE);
            UIManager.put("Table.alternateRowColor", LIGHT_CREAM);
            UIManager.put("Table.gridColor", BORDER_LIGHT);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
