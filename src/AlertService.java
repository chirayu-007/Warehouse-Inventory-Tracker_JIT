public class AlertService implements StockObserver {
    @Override
    public void onLowStock(StockItem item) {
        System.out.println("Restock Alert: Low stock for " + item.getProduct().getName() +
                " - only " + item.getQuantity() + " left (threshold " + item.getReorderThreshold() + ")");
    }
}
