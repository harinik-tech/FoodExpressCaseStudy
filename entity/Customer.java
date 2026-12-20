
package entity;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {

    private int customerID;
    private String address;
    private List<Order> orderHistory;

    // Default constructor
    public Customer() {
        super();
        this.customerID = 0;
        this.address = "";
        this.orderHistory = new ArrayList<>();
    }

    // Parameterized constructor
    public Customer(int customerID, String firstName,
                    String lastName, String phone, String address) {

        super(firstName, lastName, phone);

        this.customerID = customerID;
        this.address = address;
        this.orderHistory = new ArrayList<>();
    }

    // Getter for CustomerID
    public int getCustomerID() {
        return customerID;
    }

    // Setter for CustomerID
    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    // Getter for Address
    public String getAddress() {
        return address;
    }

    // Setter for Address
    public void setAddress(String address) {
        this.address = address;
    }

    // Getter for OrderHistory
    public List<Order> getOrderHistory() {
        return orderHistory;
    }

    // Place Order
    public void placeOrder(Order order) {

        if (order == null) {
            throw new IllegalArgumentException(
                "Order cannot be null"
            );
        }

        orderHistory.add(order);
    }
}
