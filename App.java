package techvault;

import techvault.service.InventoryService;
import techvault.service.ShopService;
import techvault.ui.MainFrame;

import javax.swing.SwingUtilities;

/** Start the TechVault desktop app. */
public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InventoryService inventory = new InventoryService();
            new MainFrame(inventory, new ShopService(inventory)).setVisible(true);
        });
    }
}
