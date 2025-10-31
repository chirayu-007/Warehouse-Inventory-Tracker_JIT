import java.io.*;
import java.util.*;

public class FileManager {

    private String basePath;

    public FileManager(String basePath) {
        this.basePath = basePath;
        File folder = new File(basePath);
        if (!folder.exists()) {
            folder.mkdirs();
            System.out.println("Created folder for warehouses: " + basePath);
        }
    }

    private String getWarehouseFilePath(String warehouseName) {
        return basePath + File.separator + warehouseName + ".txt";
    }

    public Map<String, Warehouse> loadWarehouses() {
        Map<String, Warehouse> warehouses = new HashMap<>();
        File folder = new File(basePath);
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
        if (files == null) return warehouses;

        for (File file : files) {
            String warehouseName = file.getName().replace(".txt", "");
            Warehouse warehouse = new Warehouse();
            warehouse.addObserver(new AlertService());

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length != 4) continue;

                    int id = Integer.parseInt(parts[0]);
                    String pname = parts[1];
                    int qty = Integer.parseInt(parts[2]);
                    int threshold = Integer.parseInt(parts[3]);
                    warehouse.addProduct(new Product(id, pname), qty, threshold);
                }
            } catch (IOException e) {
                System.out.println("Error reading " + file.getName() + ": " + e.getMessage());
            }

            warehouses.put(warehouseName, warehouse);
        }

        return warehouses;
    }

    public synchronized void saveWarehouse(String warehouseName, Warehouse warehouse) {
        File file = new File(getWarehouseFilePath(warehouseName));

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (StockItem item : warehouse.getItems()) {
                writer.write(item.getProduct().getId() + "," + item.getProduct().getName() + "," +
                        item.getQuantity() + "," + item.getReorderThreshold());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving " + warehouseName + ": " + e.getMessage());
        }
    }
}
