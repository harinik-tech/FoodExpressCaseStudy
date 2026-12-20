
package entity;

public class OrderItem {

    private int orderItemID;
    private MenuItem menuItem;
    private int quantity;

    // Default constructor
    public OrderItem() {
        this.orderItemID = 0;
        this.menuItem = null;
        this.quantity = 1;
    }

    // Parameterized constructor
    public OrderItem(int orderItemID, MenuItem menuItem, int quantity) {
        this.orderItemID = orderItemID;
        this.menuItem = menuItem;
        setQuantity(quantity);
    }

    // Getter and Setter for OrderItemID
    public int getOrderItemID() {
        return orderItemID;
    }

    public void setOrderItemID(int orderItemID) {
        this.orderItemID = orderItemID;
    }

    // Getter and Setter for MenuItem
    public MenuItem getMenuItem() {
        return menuItem;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    // Getter and Setter for Quantity
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Quantity must be greater than zero"
            );
        }

        this.quantity = quantity;
    }

    // Calculate subtotal
    public double subtotal() {
        if (menuItem == null) {
            throw new IllegalStateException(
                "Menu item is not assigned"
            );
        }

        return menuItem.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return "Order Item ID: " + orderItemID
                + ", Menu Item: "
                + (menuItem == null ? "Not assigned" : menuItem.getItemName())
                + ", Quantity: " + quantity
                + ", Subtotal: " + subtotal();
    }
}
