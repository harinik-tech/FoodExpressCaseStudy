
package entity;

import java.time.LocalDateTime;

public class Payment {

    private int paymentID;
    private Order order;
    private LocalDateTime paymentDate;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    // Default constructor
    public Payment() {
        this.paymentID = 0;
        this.order = null;
        this.paymentDate = null;
        this.amount = 0.0;
        this.paymentMethod = "";
        this.paymentStatus = "PENDING";
    }

    // Parameterized constructor
    public Payment(int paymentID, Order order,
                   LocalDateTime paymentDate, double amount,
                   String paymentMethod, String paymentStatus) {

        this.paymentID = paymentID;
        this.order = order;
        this.paymentDate = paymentDate;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    // Getters and Setters
    public int getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(int paymentID) {
        this.paymentID = paymentID;
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentID
                + ", Order ID: " + (order != null ? order.getOrderID() : 0)
                + ", Amount: " + amount
                + ", Method: " + paymentMethod
                + ", Status: " + paymentStatus;
    }
}

