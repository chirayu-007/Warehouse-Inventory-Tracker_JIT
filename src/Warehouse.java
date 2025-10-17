import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Warehouse {

    private Map<Integer, Product> products = new HashMap<>();
    private List<StockObserver> observers = new ArrayList<>();

    public void addObserver(StockObserver observer){
        observers.add(observer);
    }

    public void addProduct(Product product){
        if(products.containsKey(product.getId())){
            System.out.println("this product ID already exists!");
        } else{
            products.put(product.getId(), product);
            System.out.println("product added to stock");
        }
    }

    public void receiveShipment(int productId, int amount){
        Product product = products.get(productId);
        if(product != null){
            product.increaseQuantity(amount);
            System.out.println(amount + " units added for" + product.getName());
        } else{
            System.out.println("invalid product ID!");
        }
    }

    public void fulFillOrders(int productId, int amount){
        Product product = products.get(productId);
        if(product != null){
            product.decreaseQuantity(amount);
            System.out.println("your order with " + amount + " units is placed for " + product.getName());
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
            System.out.println("your  Inventory is empty");
        }else {
            for (Product p : products.values()) {
                System.out.println("product ID :" + p.getId());
                System.out.println("product name :" + p.getName());
                System.out.println("product Quantity :" + p.getQuantity());
            }
            System.out.println("----------------------\n");
        }
    }
}
