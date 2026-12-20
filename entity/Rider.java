
package entity;

public class Rider extends Person {

    private int riderID;
    private String vehicleType;
    private String status;
    private Order currentOrder;

    // Default constructor
    public Rider() {
        super();
        this.riderID = 0;
        this.vehicleType = "";
        this.status = "OFFLINE";
        this.currentOrder = null;
    }

    // Parameterized constructor
    public Rider(int riderID, String firstName, String lastName,
                 String phone, String vehicleType, String status) {

        super(firstName, lastName, phone);

        this.riderID = riderID;
        this.vehicleType = vehicleType;
        this.status = status;
        this.currentOrder = null;
    }

    // Getter and setter for RiderID
    public int getRiderID() {
        return riderID;
    }

    public void setRiderID(int riderID) {
        this.riderID = riderID;
    }

    // Getter and setter for VehicleType
    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    // Getter and setter for Status
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Getter and setter for CurrentOrder
    public Order getCurrentOrder() {
        return currentOrder;
    }

    public void setCurrentOrder(Order currentOrder) {
        this.currentOrder = currentOrder;
    }

    // Accept an order
    public void acceptOrder(Order order) {

        if (order == null) {
            throw new IllegalArgumentException(
                "Order cannot be null"
            );
        }

        if ("BUSY".equalsIgnoreCase(status)) {
            throw new IllegalStateException(
                "Busy rider cannot accept a new order"
            );
        }

        this.currentOrder = order;
        this.status = "BUSY";
    }

    // Complete delivery
    public void completeDelivery() {

        if (currentOrder == null) {
            throw new IllegalStateException(
                "No active delivery to complete"
            );
        }

        currentOrder = null;
        status = "AVAILABLE";
    }
}
