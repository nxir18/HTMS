
// import admin.ui.AdminMenu;
// import guest.ui.GuestMenu;
// import common.utils.UIHelper;
import common.filehandler.TransactionFileHandler;
import gui.MainFrame;
import javax.swing.SwingUtilities;

/**
 * Main - Hotel Reservation System Entry Point
 * Launches the Luxury JavaSwing GUI
 */
public class Main {

    public static void main(String[] args) {
        // Initialize data files
        TransactionFileHandler.initializeDataFiles();

        // Launch JavaSwing GUI
        SwingUtilities.invokeLater(() -> {
            new MainFrame();
        });
    }
}
