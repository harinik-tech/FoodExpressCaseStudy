

package entity;

public class MenuItem {

    private int itemID;
    private int restaurantID;
    private String itemName;
    private double price;

    // Default Constructor
    public MenuItem() {
        this.itemID = 0;
        this.restaurantID = 0;
        this.itemName = "";
        this.price = 0.0;
    }

    // Parameterized Constructor
    public MenuItem(int itemID, String itemName, double price) {
        this.itemID = itemID;
        this.itemName = itemName;
        this.price = 0.0;
        setPrice(price);
    }

    // Constructor with Restaurant ID
    public MenuItem(int itemID, int restaurantID,
                    String itemName, double price) {
        this.itemID = itemID;
        this.restaurantID = restaurantID;
        this.itemName = itemName;
        setPrice(price);
    }

    // Item ID Getter and Setter
    public int getItemID() {
        return itemID;
    }

    public void setItemID(int itemID) {
        this.itemID = itemID;
    }

    // Restaurant ID Getter and Setter
    public int getRestaurantID() {
        return restaurantID;
    }

    public void setRestaurantID(int restaurantID) {
        this.restaurantID = restaurantID;
    }

    // Item Name Getter and Setter
    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    // Price Getter and Setter
    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException(
                "Price cannot be negative"
            );
        }
        this.price = price;
    }

    // Update Price
    public void updatePrice(double newPrice) {
        setPrice(newPrice);
    }

    // Display Menu Item Details
    @Override
    public String toString() {
        return "Item ID: " + itemID
                + ", Restaurant ID: " + restaurantID
                + ", Item Name: " + itemName
                + ", Price: " + price;
    }
}


