
package entity;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private int restaurantID;
    private String name;
    private String cuisine;
    private String city;
    private List<MenuItem> menu;
    private int capacityPerHour;
    private int currentQueueSize;

    // Default Constructor
    public Restaurant() {
        this.restaurantID = 0;
        this.name = "";
        this.cuisine = "";
        this.city = "";
        this.menu = new ArrayList<>();
        this.capacityPerHour = 0;
        this.currentQueueSize = 0;
    }

    // Parameterized Constructor
    public Restaurant(int restaurantID, String name, int capacityPerHour) {
        this.restaurantID = restaurantID;
        this.name = name;
        this.cuisine = "";
        this.city = "";
        this.menu = new ArrayList<>();
        this.currentQueueSize = 0;
        setCapacityPerHour(capacityPerHour);
    }

    // Getters and Setters

    public int getRestaurantID() {
        return restaurantID;
    }

    public void setRestaurantID(int restaurantID) {
        this.restaurantID = restaurantID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void setMenu(List<MenuItem> menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu cannot be null");
        }
        this.menu = menu;
    }

    public int getCapacityPerHour() {
        return capacityPerHour;
    }

    public void setCapacityPerHour(int capacityPerHour) {
        if (capacityPerHour < 0 || capacityPerHour < currentQueueSize) {
            throw new IllegalArgumentException(
                "Capacity cannot be negative or less than current queue size"
            );
        }
        this.capacityPerHour = capacityPerHour;
    }

    public int getCurrentQueueSize() {
        return currentQueueSize;
    }

    public boolean isAtCapacity() {
        return currentQueueSize >= capacityPerHour;
    }

    public void acceptOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        if (isAtCapacity()) {
            throw new IllegalStateException(
                "Restaurant is at full capacity"
            );
        }

        currentQueueSize++;
    }
}


