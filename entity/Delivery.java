
package entity;

import java.time.LocalDateTime;

public class Delivery {

    private int deliveryID;
    private Order order;
    private Rider rider;
    private LocalDateTime deliveryDate;
    private String deliveryStatus;

    // Default constructor
    public Delivery() {
        this.deliveryID = 0;
        this.order = null;
        this.rider = null;
        this.deliveryDate = null;
        this.deliveryStatus = "PENDING";
    }

    // Parameterized constructor
    public Delivery(int deliveryID, Order order, Rider rider,
                    LocalDateTime deliveryDate, String deliveryStatus) {

        this.deliveryID = deliveryID;
        this.order = order;
        this.rider = rider;
        this.deliveryDate = deliveryDate;
        this.deliveryStatus = deliveryStatus;
    }

    // Getters and Setters

    public int getDeliveryID() {
        return deliveryID;
    }

    public void setDeliveryID(int deliveryID) {
        this.deliveryID = deliveryID;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Rider getRider() {
        return rider;
    }

    public void setRider(Rider rider) {
        this.rider = rider;
    }

    public LocalDateTime getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(LocalDateTime deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(String deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    @Override
    public String toString() {
        return "Delivery ID: " + deliveryID
                + ", Order ID: " + (order != null ? order.getOrderID() : 0)
                + ", Rider ID: " + (rider != null ? rider.getRiderID() : 0)
                + ", Status: " + deliveryStatus;
    }
}

