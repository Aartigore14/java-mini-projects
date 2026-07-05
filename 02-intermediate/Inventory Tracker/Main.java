package inventorytracker;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        InventoryManager inv = new InventoryManager();

        while (true){
            System.out.println("\n==== INVENTORY TRACKER ====");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Buy Product (Restock)");
            System.out.println("4. Sell Product");
            System.out.println("5. Remove Product");
            System.out.println("6. Calculate Profit");
            System.out.println("7. Display All Products");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1 :
                    System.out.print("Enter Product ID: ");
                    String addId = sc.nextLine();
                    System.out.print("Enter Product Name:");
                    String name = sc.nextLine();
                    System.out.print("Enter cost price: ");
                    double costPrice = sc.nextDouble();
                    System.out.print("Enter selling price: ");
                    double sellingPrice = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter expiry date: ");
                    String expiry = sc.nextLine();
                    Product product = new Product(addId, name, costPrice, sellingPrice, quantity, expiry);
                    inv.addProduct(product);
                break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    String searchId = sc.nextLine();
                    inv.searchProduct(searchId);
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    String buyId = sc.nextLine();
                    System.out.print("Enter quantity to restock: ");
                    int buyQty = sc.nextInt();
                    sc.nextLine();
                    inv.buyProduct(buyId, buyQty);
                    break;
                case 4:
                    System.out.print("Enter Product ID: ");
                    String sellId = sc.nextLine();
                    System.out.print("Enter quantity to sell: ");
                    int sellQty = sc.nextInt();
                    sc.nextLine();
                    inv.sellProduct(sellId, sellQty);
                    break;

                case 5:
                    System.out.print("Enter Product ID: ");
                    String removeId = sc.nextLine();
                    inv.removeProduct(removeId);
                    break;

                case 6:
                    inv.calculateProfit();
                    break;

                    case 7:
                        inv.displayAll();
                    break;
                case 8:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
