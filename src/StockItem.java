public class StockItem {
    private Product product;
    private int quantity;
    private int reorderThreshold;

    public StockItem(Product product, int quantity, int reorderThreshold) {
        this.product = product;
        this.quantity = quantity;
        this.reorderThreshold = reorderThreshold;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getReorderThreshold() {
        return reorderThreshold;
    }

    public void setReorderThreshold(int reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
    }

    public synchronized void increaseQuantity(int amount) {
        if (amount > 0) quantity += amount;
        else System.out.println("Invalid quantity amount!");
    }

    public synchronized void decreaseQuantity(int amount) {
        if (amount > 0 && amount <= quantity) quantity -= amount;
        else System.out.println("Invalid quantity or insufficient stock!");
    }
}
