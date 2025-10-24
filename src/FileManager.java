import java.io.*;
import java.util.*;

public class FileManager {

    private String filename;

    public FileManager(String filename) {
        this.filename = filename;
    }


    public Map<String, Warehouse> loadWarehouses(){
        Map<String, Warehouse> warehouses = new HashMap<>();
        File file = new File(filename);
        if(!file.exists()) return warehouses;

        try(BufferedReader reader = new BufferedReader(new FileReader(file))){
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                if(parts.length != 5) continue;

                String wname = parts[0];
                int id = Integer.parseInt(parts[1]);
                String pname = parts[2];
                int quantity = Integer.parseInt(parts[3]);
                int threshold = Integer.parseInt(parts[4]);

                Warehouse warehouse = warehouses.getOrDefault(wname, new Warehouse());
                warehouse.addObserver(new AlertService());
                warehouse.addProduct(new Product(id, pname, quantity, threshold));
                warehouses.put(wname, warehouse);
            }
        } catch(IOException e){
            System.out.println("Error loading file: " + e.getMessage());
        }

        return warehouses;
    }


    public synchronized void saveWarehouses(Map<String, Warehouse> warehouses){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) { // overwrite
            for(Map.Entry<String, Warehouse> entry : warehouses.entrySet()){
                String wname = entry.getKey();
                Warehouse warehouse = entry.getValue();
                for(Product p : warehouse.getProducts()){
                    writer.write(wname + "," + p.getId() + "," + p.getName() + "," + p.getQuantity() + "," + p.getReorderThreshold());
                    writer.newLine();
                }
            }
        } catch(IOException e){
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

}
