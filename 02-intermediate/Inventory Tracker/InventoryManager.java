package inventorytracker;
import java.util.HashMap;

public class InventoryManager {
    HashMap <String,Product> inventory = new HashMap<>();
    double totalRevenue = 0;
    double totalCost = 0;

    public void addProduct( Product product){
        if (inventory.containsKey(product.getProductID())) {
            System.out.println("Product already exists!");
        }
        else{
            inventory.put(product.getProductID(),product);
        }
    }

    public void searchProduct(String productID){
        if(inventory.containsKey(productID)){
            Product product = inventory.get(productID);
            System.out.println("ID: " + product.getProductID() +
                    " | Name: " + product.getProductName() +
                    " | Price: " + product.getSellingPrice() +
                    " | Quantity: " + product.getQuantity() +
                    " | Expiry: " + product.getExpiryDate());
        } else {
            System.out.println("Product Not Found!!");
        }
    }

    public void sellProduct(String productID, int quantitySold){
         Product product = inventory.get(productID);
        if (product != null && product.getQuantity() >= quantitySold){
            product.setQuantity(product.getQuantity()-quantitySold);
            totalRevenue += product.getSellingPrice() * quantitySold;
            System.out.println("Sold " + quantitySold + " units of " + product.getProductName());
        } else {
            System.out.println("Insufficient Stock or Product Not Found!");
        }
    }
     public void buyProduct(String productID,int quantityAdded){
         Product product = inventory.get(productID);
         if (product != null){
             product.setQuantity(product.getQuantity()+quantityAdded);
             totalCost+=product.getCostPrice() * quantityAdded;
             System.out.println("Added "+quantityAdded+" units of "+product.getProductName());
         }else{
             System.out.println("Product not found");
         }
     }

     public void removeProduct(String productID) {
        Product product = inventory.get(productID);
         if ( product != null) {
             inventory.remove(productID);
             System.out.println("Product removed successfully!");
         } else {
             System.out.println("Product not found!");
         }

     }
     public void calculateProfit() {
         double profit = totalRevenue - totalCost;
         System.out.println("Total Revenue: ₹" + totalRevenue +
                 " | Total Cost: ₹" + totalCost +
                 " | Profit/Loss: ₹" + profit);
     }

    public void displayAll(){
        if (inventory.isEmpty()){
            System.out.println("No products in inventory!!");
            return;
        }
        System.out.println("====Inventory Tracker====");
        for (Product product : inventory.values()){
            System.out.println("ID: " + product.getProductID() +
                    " | Name: " + product.getProductName() +
                    " | Cost: ₹" + product.getCostPrice() +
                    " | Price: ₹" + product.getSellingPrice() +
                    " | Qty: " + product.getQuantity() +
                    " | Expiry: " + product.getExpiryDate());
        }
    }
}
