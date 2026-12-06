package techvault;

import techvault.data.SeedData;
import techvault.ds.CustomQueue;
import techvault.model.Product;
import techvault.storage.ProductStore;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Phase 1 console check: proves the queue, the sample data and the CSV save/load work. */
public class Main {
    public static void main(String[] args) throws Exception {
        Path file = Paths.get("data", "products.csv");
        CustomQueue<Product> q;
        if (Files.exists(file)) { q = ProductStore.load(file); System.out.println("Loaded " + file); }
        else { q = SeedData.build(); ProductStore.save(q, file); System.out.println("Created sample data: " + file); }

        System.out.println("size()   = " + q.size());
        System.out.println("isEmpty()= " + q.isEmpty());
        System.out.println("FRONT    = " + q.peek());
        System.out.println("REAR     = " + q.peekRear());

        Product extra = new Product("P999", "Test Mouse", "Demo", "Accessories", "Wireless Mice", "T1",
                "Basic", 800, 1000, 5, "Demo item");
        q.enqueue(extra);
        System.out.println("After enqueue, REAR = " + q.peekRear() + ", size = " + q.size());

        Product out = q.dequeue();
        System.out.println("Dequeued FRONT = " + out + ", new FRONT = " + q.peek());

        boolean removed = q.remove(p -> p.getId().equals("P003"));
        System.out.println("Removed P003 from the middle: " + removed + ", size = " + q.size());
        System.out.println("FRONT still " + q.peek() + " (FIFO order kept)");

        int low = 0, outOfStock = 0;
        for (Product p : q.display()) { if (p.isLowStock()) low++; if (p.isOutOfStock()) outOfStock++; }
        System.out.println("Low stock: " + low + ", out of stock: " + outOfStock);

        ProductStore.save(q, Paths.get("data", "products_test.csv"));
        System.out.println("Reloaded count = " + ProductStore.load(Paths.get("data", "products_test.csv")).size());
    }
}
