public class Product {

    int id;
    String name;
    int quantity;
    int reorderThreshold;

    public Product(int id, String name, int quantity, int reorderThreshold) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.reorderThreshold = reorderThreshold;
    }

    public Product() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getReorderThreshold() {
        return reorderThreshold;
    }

    public void setReorderThreshold(int reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void increaseQuantity(int amount){
        if(amount > 0){
            quantity = quantity + amount;
        }
        else{
            System.out.println("invalid quantity amount!");
        }
    }

    public void decreaseQuantity(int amount){
        if(amount > 0 && amount <= quantity){
            quantity = quantity - amount;
        }
        else{
            System.out.println("invalid quantity or insufficient  stock!");
        }
    }
}
