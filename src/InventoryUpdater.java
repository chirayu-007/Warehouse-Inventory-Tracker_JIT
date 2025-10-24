import java.util.Map;

public class InventoryUpdater implements Runnable {

    public enum ActionType { RECEIVE_SHIPMENT, FULFILL_ORDER }

    private Warehouse warehouse;
    private int productId;
    private int quantity;
    private ActionType action;
    private FileManager fileManager;
    private Map<String, Warehouse> warehouses; // all warehouses

    public InventoryUpdater(Warehouse warehouse, int productId, int quantity, ActionType action,
                            FileManager fileManager, Map<String, Warehouse> warehouses){
        this.warehouse = warehouse;
        this.productId = productId;
        this.quantity = quantity;
        this.action = action;
        this.fileManager = fileManager;
        this.warehouses = warehouses;
    }

    @Override
    public void run() {
        switch(action){
            case RECEIVE_SHIPMENT -> warehouse.receiveShipment(productId, quantity);
            case FULFILL_ORDER -> warehouse.fulFillOrders(productId, quantity);
        }

        fileManager.saveWarehouses(warehouses);
    }
}
