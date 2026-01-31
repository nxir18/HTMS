package common.utils;

import java.util.Scanner;

/**
 * UIHelper - Luxury 5-Star Hotel Console UI Framework
 * Inspired by Okada Manila and Conrad Hotel aesthetics
 */
public class UIHelper {

    // ==================== LUXURY COLOR PALETTE ====================
    // Gold & Champagne Luxury Colors (256-color palette)
    public static final String GOLD = "\u001B[38;5;220m"; // Primary luxury gold
    public static final String DEEP_GOLD = "\u001B[38;5;178m"; // Rich gold accent
    public static final String CHAMPAGNE = "\u001B[38;5;223m"; // Soft champagne
    public static final String CREAM = "\u001B[38;5;230m"; // Elegant cream
    public static final String ROSE_GOLD = "\u001B[38;5;217m"; // Rose gold accent
    public static final String VIP_RED = "\u001B[38;5;196m"; // VIP/Premium red (Okada)

    // Backgrounds for luxury highlights
    public static final String BG_GOLD = "\u001B[48;5;220m";
    public static final String BG_DEEP_GOLD = "\u001B[48;5;178m";
    public static final String BG_BLACK = "\u001B[40m";
    public static final String BG_CREAM = "\u001B[48;5;230m";
    public static final String BG_VIP_RED = "\u001B[48;5;196m"; // VIP background

    // Standard ANSI Colors (maintaining compatibility)
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Bright Colors
    public static final String BRIGHT_BLACK = "\u001B[90m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String BRIGHT_PURPLE = "\u001B[95m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_WHITE = "\u001B[97m";

    // Bold Text
    public static final String BOLD = "\u001B[1m";
    public static final String BOLD_WHITE = "\u001B[1;97m";
    public static final String BOLD_RED = "\u001B[1;31m";
    public static final String BOLD_GREEN = "\u001B[1;32m";
    public static final String BOLD_YELLOW = "\u001B[1;33m";
    public static final String BOLD_BLUE = "\u001B[1;34m";
    public static final String BOLD_PURPLE = "\u001B[1;35m";
    public static final String BOLD_CYAN = "\u001B[1;36m";

    // ==================== LUXURY ICONS & DECORATORS ====================
    public static final String ICON_CROWN = "♔"; // VIP/Presidential
    public static final String ICON_DIAMOND = "◆"; // Luxury decorator
    public static final String ICON_STAR = "✧"; // Elegance
    public static final String ICON_ORNAMENT = "❖"; // Ornamental
    public static final String ICON_CHECK = "✓";
    public static final String ICON_CROSS = "✗";

    // Room Type Icons
    public static final String ICON_BED = "🛏";
    public static final String ICON_SPA = "♨";
    public static final String ICON_WINE = "🍷";
    public static final String ICON_CONCIERGE = "🎩";

    // Box Drawing - Double Line for Premium Feel
    public static final String TOP_LEFT = "╔";
    public static final String TOP_RIGHT = "╗";
    public static final String BOTTOM_LEFT = "╚";
    public static final String BOTTOM_RIGHT = "╝";
    public static final String HORIZONTAL = "═";
    public static final String VERTICAL = "║";
    public static final String T_DOWN = "╦";
    public static final String T_UP = "╩";
    public static final String T_RIGHT = "╠";
    public static final String T_LEFT = "╣";
    public static final String CROSS = "╬";

    // Single Line Box Drawing
    public static final String S_TOP_LEFT = "┌";
    public static final String S_TOP_RIGHT = "┐";
    public static final String S_BOTTOM_LEFT = "└";
    public static final String S_BOTTOM_RIGHT = "┘";
    public static final String S_HORIZONTAL = "─";
    public static final String S_VERTICAL = "│";

    private static Scanner scanner = new Scanner(System.in);

    /**
     * Clear the console screen
     */
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    /**
     * Print luxury header with gold accents and diamond decorators
     */
    public static void printHeader(String title) {
        int width = 90;
        int padding = (width - title.length() - 2) / 2;

        System.out.println("\n");
        // Top border with diamonds
        System.out.println(GOLD + "  " + ICON_DIAMOND + " " + TOP_LEFT + HORIZONTAL.repeat(width) + TOP_RIGHT + " "
                + ICON_DIAMOND + RESET);

        // Empty line
        System.out.println(GOLD + "    " + VERTICAL + " ".repeat(width) + VERTICAL + RESET);

        // Title with gold background
        System.out.println(GOLD + "    " + VERTICAL + RESET + " ".repeat(padding) +
                BG_DEEP_GOLD + BOLD_WHITE + " " + title + " " + RESET +
                " ".repeat(width - padding - title.length() - 2) +
                GOLD + VERTICAL + RESET);

        // Empty line
        System.out.println(GOLD + "    " + VERTICAL + " ".repeat(width) + VERTICAL + RESET);

        // Bottom border
        System.out.println(GOLD + "  " + ICON_DIAMOND + " " + BOTTOM_LEFT + HORIZONTAL.repeat(width) + BOTTOM_RIGHT
                + " " + ICON_DIAMOND + RESET);
        System.out.println();
    }

    /**
     * Print luxury section header with champagne background
     */
    public static void printSectionHeader(String title) {
        System.out.println("\n  " + BG_DEEP_GOLD + BOLD_WHITE + " " + title + " " + RESET);
    }

    /**
     * Print luxury menu item with gold number box
     */
    public static void printMenuItem(String number, String text) {
        System.out.println("    " + BG_DEEP_GOLD + BOLD_WHITE + " " + number + " " + RESET +
                "  " + CREAM + text + RESET);
    }

    /**
     * Print menu item with custom icon (luxury version)
     */
    public static void printMenuItemWithIcon(String number, String text, String icon) {
        System.out.println("    " + BG_DEEP_GOLD + BOLD_WHITE + " " + number + " " + RESET +
                " " + GOLD + icon + RESET + " " + CREAM + text + RESET);
    }

    /**
     * Print stunning VIP room card with luxury design
     */
    public static void printVIPRoomCard(String roomNumber, String roomType, double price, int floor,
            int maxOccupancy, String amenities, String roomId, boolean isVIP) {
        System.out.println();
        System.out.println("  " + GOLD + TOP_LEFT + HORIZONTAL.repeat(84) + TOP_RIGHT + RESET);

        // Header with VIP badge if applicable
        String vipBadge = isVIP ? "  " + BG_VIP_RED + BOLD_WHITE + " VIP " + RESET : "";
        System.out.println("  " + GOLD + VERTICAL + RESET + " " +
                GOLD + ICON_CROWN + " " + BOLD_WHITE + roomType.toUpperCase() + " " + roomNumber + RESET +
                vipBadge +
                " ".repeat(Math.max(0, 84 - roomNumber.length() - roomType.length() - (isVIP ? 14 : 8))) +
                GOLD + VERTICAL + RESET);

        // Separator
        System.out.println("  " + GOLD + T_RIGHT + HORIZONTAL.repeat(84) + T_LEFT + RESET);

        // Empty line for spacing
        System.out.println("  " + GOLD + VERTICAL + " ".repeat(84) + VERTICAL + RESET);

        // Nightly Rate
        String priceStr = String.format("₱%,.2f", price);
        System.out.println("  " + GOLD + VERTICAL + RESET +
                "   " + CHAMPAGNE + ICON_STAR + " Nightly Rate:" + RESET +
                "  " + DEEP_GOLD + BOLD + priceStr + RESET +
                " ".repeat(Math.max(0, 84 - priceStr.length() - 21)) +
                GOLD + VERTICAL + RESET);

        // Floor and Occupancy
        String floorStr = (floor == 1) ? "Ground Floor" : (floor == 2) ? "Executive Floor 2" : "Premium Floor " + floor;
        System.out.println("  " + GOLD + VERTICAL + RESET +
                "   " + CHAMPAGNE + ICON_DIAMOND + " Floor Level:" + RESET + " " + floorStr +
                " ".repeat(Math.max(0, 84 - floorStr.length() - 19)) +
                GOLD + VERTICAL + RESET);

        String guestStr = "Up to " + maxOccupancy + " Distinguished Guests";
        System.out.println("  " + GOLD + VERTICAL + RESET +
                "   " + CHAMPAGNE + ICON_CROWN + " Accommodates:" + RESET + " " + guestStr +
                " ".repeat(Math.max(0, 84 - guestStr.length() - 20)) +
                GOLD + VERTICAL + RESET);

        // Empty line
        System.out.println("  " + GOLD + VERTICAL + " ".repeat(84) + VERTICAL + RESET);

        // Amenities header
        System.out.println("  " + GOLD + VERTICAL + RESET +
                "   " + CHAMPAGNE + "Amenities & Services:" + RESET +
                " ".repeat(63) +
                GOLD + VERTICAL + RESET);

        // Parse and display amenities elegantly
        String[] amenityList = amenities.split(",");
        for (int i = 0; i < amenityList.length; i += 2) {
            String line = "   • " + amenityList[i].trim();
            if (i + 1 < amenityList.length) {
                line += "     • " + amenityList[i + 1].trim();
            }
            System.out.println("  " + GOLD + VERTICAL + RESET +
                    "   " + CREAM + line + RESET +
                    " ".repeat(Math.max(0, 84 - line.length() - 3)) +
                    GOLD + VERTICAL + RESET);
        }

        // Empty line
        System.out.println("  " + GOLD + VERTICAL + " ".repeat(84) + VERTICAL + RESET);

        // Room ID footer
        System.out.println("  " + GOLD + VERTICAL + RESET +
                "   " + CHAMPAGNE + "[Suite ID: " + roomId + "]" + RESET +
                " ".repeat(84 - roomId.length() - 16) +
                GOLD + VERTICAL + RESET);

        // Bottom border
        System.out.println("  " + GOLD + BOTTOM_LEFT + HORIZONTAL.repeat(84) + BOTTOM_RIGHT + RESET);
    }

    /**
     * Print luxury premium box
     */
    public static void printPremiumBox(String content, String colorCode) {
        int width = 86;
        String[] lines = content.split("\n");

        System.out.println("\n" + colorCode + "  " + TOP_LEFT + HORIZONTAL.repeat(width) + TOP_RIGHT + RESET);
        for (String line : lines) {
            int padding = width - line.length() - 2;
            System.out.println(colorCode + "  " + VERTICAL + RESET + " " + line + " ".repeat(Math.max(0, padding)) + " "
                    + colorCode + VERTICAL + RESET);
        }
        System.out.println(colorCode + "  " + BOTTOM_LEFT + HORIZONTAL.repeat(width) + BOTTOM_RIGHT + RESET + "\n");
    }

    /**
     * Print success message with luxury styling
     */
    public static void printSuccess(String message) {
        System.out.println(DEEP_GOLD + "  " + ICON_CHECK + " " + BOLD + message + RESET);
    }

    /**
     * Print error message
     */
    public static void printError(String message) {
        System.out.println(VIP_RED + "  " + ICON_CROSS + " " + BOLD + "We sincerely apologize: " + message + RESET);
    }

    /**
     * Print warning message
     */
    public static void printWarning(String message) {
        System.out.println(CHAMPAGNE + "  ⚠ " + BOLD + message + RESET);
    }

    /**
     * Print info message
     */
    public static void printInfo(String message) {
        System.out.println(GOLD + "  ℹ " + BOLD + message + RESET);
    }

    /**
     * Get input with luxury prompt
     */
    public static String getInput(String prompt) {
        System.out.print("  " + GOLD + "▸ " + CREAM + prompt + RESET + " ");
        return scanner.nextLine().trim();
    }

    /**
     * Get integer input with validation
     */
    public static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print("  " + GOLD + "▸ " + CREAM + prompt + RESET + " ");
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printError("Invalid entry. Please try again.");
            }
        }
    }

    /**
     * Get double input with validation
     */
    public static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print("  " + GOLD + "▸ " + CREAM + prompt + RESET + " ");
                String input = scanner.nextLine().trim();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                printError("Invalid amount. Please try again.");
            }
        }
    }

    /**
     * Get yes/no confirmation
     */
    public static boolean getConfirmation(String prompt) {
        while (true) {
            String input = getInput(prompt + " (yes/no):");
            if (input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes")) {
                return true;
            } else if (input.equalsIgnoreCase("n") || input.equalsIgnoreCase("no")) {
                return false;
            }
            printError("Please enter 'yes' or 'no'");
        }
    }

    /**
     * Pause with luxury styling
     */
    public static void pause() {
        System.out.print("\n  " + BG_DEEP_GOLD + BOLD_WHITE + " Press Enter to continue " + ICON_DIAMOND + " " + RESET);
        scanner.nextLine();
    }

    /**
     * Print luxury table header
     */
    public static void printTableHeader(String... headers) {
        int columnWidth = 22;

        // Top border
        System.out.print("  " + GOLD + TOP_LEFT);
        for (int i = 0; i < headers.length; i++) {
            System.out.print(HORIZONTAL.repeat(columnWidth));
            if (i < headers.length - 1) {
                System.out.print(T_DOWN);
            }
        }
        System.out.println(TOP_RIGHT + RESET);

        // Headers
        System.out.print("  " + GOLD + VERTICAL + RESET);
        for (String header : headers) {
            int padding = columnWidth - header.length() - 2;
            System.out.print(" " + BG_DEEP_GOLD + BOLD_WHITE + header + RESET +
                    " ".repeat(Math.max(0, padding)) + " " + GOLD + VERTICAL + RESET);
        }
        System.out.println();

        // Separator
        System.out.print("  " + GOLD + T_RIGHT);
        for (int i = 0; i < headers.length; i++) {
            System.out.print(HORIZONTAL.repeat(columnWidth));
            if (i < headers.length - 1) {
                System.out.print(CROSS);
            }
        }
        System.out.println(T_LEFT + RESET);
    }

    /**
     * Print table row with alternating colors
     */
    private static int rowCount = 0;

    public static void printTableRow(String... columns) {
        int columnWidth = 22;
        String rowColor = (rowCount % 2 == 0) ? CREAM : WHITE;
        rowCount++;

        System.out.print("  " + GOLD + VERTICAL + RESET);
        for (String column : columns) {
            String displayText = column.length() > columnWidth - 2 ? column.substring(0, columnWidth - 5) + "..."
                    : column;
            int padding = columnWidth - displayText.length() - 2;
            System.out.print(" " + rowColor + displayText + RESET +
                    " ".repeat(Math.max(0, padding)) + " " + GOLD + VERTICAL + RESET);
        }
        System.out.println();
    }

    /**
     * Print table footer
     */
    public static void printTableFooter(int columns) {
        int columnWidth = 22;

        System.out.print("  " + GOLD + BOTTOM_LEFT);
        for (int i = 0; i < columns; i++) {
            System.out.print(HORIZONTAL.repeat(columnWidth));
            if (i < columns - 1) {
                System.out.print(T_UP);
            }
        }
        System.out.println(BOTTOM_RIGHT + RESET);
        rowCount = 0;
    }

    /**
     * Print luxury welcome banner
     */
    public static void printWelcomeBanner() {
        clearScreen();

        System.out.println("\n\n");
        System.out.println(
                GOLD + "  ╔════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println(GOLD + "  ║" + RESET
                + "                                                                                        " + GOLD
                + "║");
        System.out.println(GOLD + "  ║" + DEEP_GOLD
                + "      ██╗     ██╗   ██╗██╗  ██╗██╗   ██╗██████╗ ██╗   ██╗    ███████╗██╗   ██╗██╗████████╗███████╗"
                + GOLD + "║");
        System.out.println(GOLD + "  ║" + DEEP_GOLD
                + "      ██║     ██║   ██║╚██╗██╔╝██║   ██║██╔══██╗╚██╗ ██╔╝    ██╔════╝██║   ██║██║╚══██╔══╝██╔════╝"
                + GOLD + "║");
        System.out.println(GOLD + "  ║" + CHAMPAGNE
                + "      ██║     ██║   ██║ ╚███╔╝ ██║   ██║██████╔╝ ╚████╔╝     ███████╗██║   ██║██║   ██║   █████╗  "
                + GOLD + "║");
        System.out.println(GOLD + "  ║" + CHAMPAGNE
                + "      ██║     ██║   ██║ ██╔██╗ ██║   ██║██╔══██╗  ╚██╔╝      ╚════██║██║   ██║██║   ██║   ██╔══╝  "
                + GOLD + "║");
        System.out.println(GOLD + "  ║" + CREAM
                + "      ███████╗╚██████╔╝██╔╝ ██╗╚██████╔╝██║  ██║   ██║       ███████║╚██████╔╝██║   ██║   ███████╗"
                + GOLD + "║");
        System.out.println(GOLD + "  ║" + CREAM
                + "      ╚══════╝ ╚═════╝ ╚═╝  ╚═╝ ╚═════╝ ╚═╝  ╚═╝   ╚═╝       ╚══════╝ ╚═════╝ ╚═╝   ╚═╝   ╚══════╝"
                + GOLD + "║");
        System.out.println(GOLD + "  ║" + RESET
                + "                                                                                        " + GOLD
                + "║");
        System.out.println(GOLD + "  ║" + RESET + "                          " + BG_DEEP_GOLD + BOLD_WHITE
                + " HOTEL & RESORT " + RESET + "                                       " + GOLD + "║");
        System.out.println(GOLD + "  ║" + RESET
                + "                                                                                        " + GOLD
                + "║");
        System.out.println(GOLD + "  ║" + RESET + "                    " + CHAMPAGNE + ICON_DIAMOND
                + " Where Luxury Meets Excellence " + ICON_DIAMOND + RESET + "                            " + GOLD
                + "║");
        System.out.println(GOLD + "  ║" + RESET
                + "                                                                                        " + GOLD
                + "║");
        System.out.println(
                GOLD + "  ╚════════════════════════════════════════════════════════════════════════════════════════╝"
                        + RESET);
        System.out.println();
    }

    /**
     * Print loading animation
     */
    public static void showLoading(String message) {
        System.out.print("  " + GOLD + message + RESET);
        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(300);
                System.out.print(GOLD + "." + RESET);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    /**
     * Print divider
     */
    public static void printDivider() {
        System.out.println("  " + GOLD + S_HORIZONTAL.repeat(88) + RESET);
    }

    /**
     * Close scanner
     */
    public static void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
