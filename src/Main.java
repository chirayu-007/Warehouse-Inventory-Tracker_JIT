import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse();
        AlertService alertService = new AlertService();
        warehouse.addObserver(alertService);

        Scanner sc = new Scanner(System.in);
        int choice;

        do{
            System.out.println("=== Warehouse Inventory Tracker ===");
            System.out.println("1. Add Product");
            System.out.println("2. Receive Shipment");
            System.out.println("3. Fulfill Order");
            System.out.println("4. Show Inventory");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice){
                case 1 :
                    System.out.print("Enter product ID :");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter product Name :");
                    String name = sc.nextLine();
                    System.out.print("Enter Product QUantity :");
                    int quantity = sc.nextInt();
                    System.out.print("Enter Product Threshold :");
                    int threshold = sc.nextInt();
                    Product product = new Product(id, name, quantity, threshold);
                    warehouse.addProduct(product);
                    break;

                case 2 :
                    System.out.print("Enter product ID to Receive Shipment :");
                    int shId = sc.nextInt();
                    System.out.print("Enter qunatity to add :");
                    int shQuantity = sc.nextInt();
                    warehouse.receiveShipment(shId, shQuantity);
                    break;

                case 3 :
                    System.out.print("Enter product Id :");
                    int pId = sc.nextInt();
                    System.out.print("Enter quantity :");
                    int pQuantity = sc.nextInt();
                    warehouse.fulFillOrders(pId, pQuantity);
                    break;

                case 4 :
                    warehouse.showInventory();
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }while(choice != 0);
            sc.close();
    }
}