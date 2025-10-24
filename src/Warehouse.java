import java.io.*;
import java.util.*;

public class Warehouse {

    private Map<Integer, Product> products = new HashMap<>();
    private List<StockObserver> observers = new ArrayList<>();

    public void addObserver(StockObserver observer){
        observers.add(observer);
    }

    public synchronized  void addProduct(Product product){
        if(products.containsKey(product.getId())){
            System.out.println("this product ID already exists!");
        } else{
            products.put(product.getId(), product);
            System.out.println("product added to stock");
        }
    }

    public synchronized  void receiveShipment(int productId, int amount){
        Product product = products.get(productId);
        if(product != null){
            product.increaseQuantity(amount);
            System.out.println("\n"+amount + " units added for" + product.getName());
        } else{
            System.out.println("invalid product ID!");
        }
    }

    public synchronized  void fulFillOrders(int productId, int amount){
        Product product = products.get(productId);
        if(product != null){
            product.decreaseQuantity(amount);
            System.out.println("\nyour order with " + amount + " units is placed for " + product.getName());
            checkQuantity(product);
        }else{
            System.out.println("invalid product ID!");
        }
    }

    public void checkQuantity(Product product){
        if(product.getQuantity() < product.getReorderThreshold()){
            notifyObservers(product);
        }
    }

    public  void  notifyObservers(Product product){
        for(StockObserver obs : observers){
            obs.onLowStock(product);
        }
    }

    public void showInventory(){
        System.out.println("\n------------------Current Inventory------------------");
        if(products.isEmpty()){
            System.out.println("Inventory is empty");
        } else {
            for(Product p : products.values()){
                System.out.println("Product ID: " + p.getId());
                System.out.println("Product Name: " + p.getName());
                System.out.println("Quantity: " + p.getQuantity());
                System.out.println("Reorder Threshold: " + p.getReorderThreshold());
                System.out.println("----------------------");
            }
        }
    }

    public Collection<Product> getProducts(){
        return products.values();
    }
}
