package techvault;

import techvault.service.FeaturedService;
import techvault.service.InventoryService;
import techvault.service.ReportService;
import techvault.service.RequestService;
import techvault.service.SettingsStore;
import techvault.service.ShopService;
import techvault.ui.MainFrame;

import javax.swing.SwingUtilities;

/** Start the TechVault desktop app. */
public class App {
    public static void main(String[] args) {
        SettingsStore.load();
        SwingUtilities.invokeLater(() -> {
            InventoryService inventory = new InventoryService();
            ShopService shop = new ShopService(inventory);
            new MainFrame(inventory, shop, new RequestService(inventory), new FeaturedService(inventory),
                    new ReportService(inventory, shop)).setVisible(true);
        });
    }
}
