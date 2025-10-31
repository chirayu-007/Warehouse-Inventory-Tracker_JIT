import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    private static final String BASE_PATH = "C:\\Users\\Hp\\Downloads\\spring-boot-projects\\warehouses";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExecutorService executor = Executors.newFixedThreadPool(5);

        FileManager fileManager = new FileManager(BASE_PATH);
        Map<String, Warehouse> warehouses = fileManager.loadWarehouses();

        Warehouse selectedWarehouse = null;

        while (true) {
            System.out.println("\n=== Warehouse Management ===");
            System.out.println("1. Select / Create Warehouse");
            System.out.println("2. Add Product");
            System.out.println("3. Receive Shipment");
            System.out.println("4. Fulfill Order");
            System.out.println("5. Show Inventory");
            System.out.println("6. List Warehouses");
            System.out.println("7. Save & Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter warehouse name: ");
                    String name = sc.nextLine();
                    selectedWarehouse = warehouses.get(name);
                    if (selectedWarehouse == null) {
                        selectedWarehouse = new Warehouse();
                        selectedWarehouse.addObserver(new AlertService());
                        warehouses.put(name, selectedWarehouse);
                        System.out.println("Created new warehouse: " + name);
                    } else {
                        System.out.println("Selected existing warehouse: " + name);
                    }
                    break;

                case 2:
                    if (selectedWarehouse == null) {
                        System.out.println("Select a warehouse first!");
                        break;
                    }
                    System.out.print("Enter product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter product name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    System.out.print("Enter reorder threshold: ");
                    int threshold = sc.nextInt();
                    Product product = new Product(id, pname);
                    selectedWarehouse.addProduct(product, qty, threshold);
                    break;

                case 3:
                    if (selectedWarehouse == null) {
                        System.out.println("Select a warehouse first!");
                        break;
                    }
                    System.out.print("Enter product ID: ");
                    int shId = sc.nextInt();
                    System.out.print("Enter quantity to add: ");
                    int shQty = sc.nextInt();
                    executor.submit(new InventoryUpdater(selectedWarehouse, shId, shQty,
                            InventoryUpdater.ActionType.RECEIVE_SHIPMENT, fileManager, warehouses));
                    break;

                case 4:
                    if (selectedWarehouse == null) {
                        System.out.println("Select a warehouse first!");
                        break;
                    }
                    System.out.print("Enter product ID: ");
                    int pId = sc.nextInt();
                    System.out.print("Enter quantity to fulfill: ");
                    int pQty = sc.nextInt();
                    executor.submit(new InventoryUpdater(selectedWarehouse, pId, pQty,
                            InventoryUpdater.ActionType.FULFILL_ORDER, fileManager, warehouses));
                    break;

                case 5:
                    if (selectedWarehouse == null) {
                        System.out.println("Select a warehouse first!");
                        break;
                    }
                    selectedWarehouse.showInventory();
                    break;

                case 6:
                    System.out.println("Available warehouses:");
                    for (String wname : warehouses.keySet()) {
                        System.out.println("- " + wname);
                    }
                    break;

                case 7:
                    for (Map.Entry<String, Warehouse> entry : warehouses.entrySet()) {
                        fileManager.saveWarehouse(entry.getKey(), entry.getValue());
                    }
                    executor.shutdown();
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
