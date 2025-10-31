import java.util.*;

public class Warehouse {

    private Map<Integer, StockItem> inventory = new HashMap<>();
    private List<StockObserver> observers = new ArrayList<>();

    public void addObserver(StockObserver observer) {
        observers.add(observer);
    }

    public synchronized void addProduct(Product product, int quantity, int threshold) {
        if (inventory.containsKey(product.getId())) {
            System.out.println("This product ID already exists!");
        } else {
            inventory.put(product.getId(), new StockItem(product, quantity, threshold));
            System.out.println("Product added to stock");
        }
    }

    public synchronized void receiveShipment(int productId, int amount) {
        StockItem item = inventory.get(productId);
        if (item != null) {
            item.increaseQuantity(amount);
            System.out.println("\n" + amount + " units added for " + item.getProduct().getName());
        } else {
            System.out.println("Invalid product ID!");
        }
    }

    public synchronized void fulFillOrders(int productId, int amount) {
        StockItem item = inventory.get(productId);
        if (item != null) {
            item.decreaseQuantity(amount);
            System.out.println("\nYour order with " + amount + " units is placed for " + item.getProduct().getName());
            checkQuantity(item);
        } else {
            System.out.println("Invalid product ID!");
        }
    }

    public void checkQuantity(StockItem item) {
        if (item.getQuantity() < item.getReorderThreshold()) {
            notifyObservers(item);
        }
    }

    public void notifyObservers(StockItem item) {
        for (StockObserver obs : observers) {
            obs.onLowStock(item);
        }
    }

    public void showInventory() {
        System.out.println("\n------------------Current Inventory------------------");
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty");
        } else {
            for (StockItem item : inventory.values()) {
                System.out.println("Product ID: " + item.getProduct().getId());
                System.out.println("Product Name: " + item.getProduct().getName());
                System.out.println("Quantity: " + item.getQuantity());
                System.out.println("Reorder Threshold: " + item.getReorderThreshold());
                System.out.println("----------------------");
            }
        }
    }

    public Collection<StockItem> getItems() {
        return inventory.values();
    }
}
