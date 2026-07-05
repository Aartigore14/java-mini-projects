package inventorytracker;
public class Product {
    private String productID = "";
    private String productName = "";
    private double costPrice ;
    private double sellingPrice ;
    private int quantity ;
    private String expiryDate ;

    public Product(String productID,String productName,double costPrice,double sellingPrice, int quantity, String expiryDate){
        this.productID = productID;
        this.productName = productName;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getProductID(){
        return productID;
    }
    public String getProductName(){
        return productName;
    }
    public double getCostPrice() {
        return costPrice;
    }
    public double getSellingPrice() {
        return sellingPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

}
