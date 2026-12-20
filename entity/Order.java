
package entity;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private int orderID;
    private Customer customer;
    private Restaurant restaurant;
    private List<OrderItem> items;
    private Rider rider;
    private String status;

    // Default constructor
    public Order() {
        this.orderID = 0;
        this.customer = null;
        this.restaurant = null;
        this.items = new ArrayList<>();
        this.rider = null;
        this.status = "PLACED";
    }

    // Parameterized constructor
    public Order(int orderID, Customer customer,
                 Restaurant restaurant, List<OrderItem> items) {

        this.orderID = orderID;
        this.customer = customer;
        this.restaurant = restaurant;
        this.items = new ArrayList<>();

        if (items != null) {
            this.items.addAll(items);
        }

        this.rider = null;
        this.status = "PLACED";
    }

    // Getters and Setters
    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException(
                "Order must contain at least one item"
            );
        }

        this.items = new ArrayList<>(items);
    }

    public Rider getRider() {
        return rider;
    }

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Calculate total amount
    public double calculateTotal() {
        double total = 0.0;

        for (OrderItem item : items) {
            total += item.subtotal();
        }

        return total;
    }

    // Add an item to the order
    public void addItem(OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException(
                "Order item cannot be null"
            );
        }

        items.add(item);
    }

    // Assign rider to order
    public void assignRider(Rider rider) {
        if (rider == null) {
            throw new IllegalArgumentException(
                "Rider cannot be null"
            );
        }

        if ("BUSY".equalsIgnoreCase(rider.getStatus())) {
            throw new IllegalStateException(
                "Busy rider cannot accept a new order"
            );
        }

        rider.acceptOrder(this);
        this.rider = rider;
    }

    // Mark order as delivered
    public void markDelivered() {
        this.status = "DELIVERED";
    }

    @Override
    public String toString() {
        return "Order ID: " + orderID
                + ", Status: " + status
                + ", Total: " + calculateTotal();
    }
}
