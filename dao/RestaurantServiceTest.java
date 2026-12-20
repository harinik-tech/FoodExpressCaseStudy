
package dao;

import entity.Restaurant;

public class RestaurantServiceTest {

    public static void main(String[] args) {

        RestaurantServiceImpl service = new RestaurantServiceImpl();

        // 1. ADD RESTAURANT
        Restaurant restaurant = new Restaurant(0, "Test Restaurant", 10);
        restaurant.setCuisine("Indian");
        restaurant.setCity("Chennai");

        service.addRestaurant(restaurant);

        int id = restaurant.getRestaurantID();

        System.out.println("Restaurant added successfully!");
        System.out.println("Generated ID: " + id);

        // 2. GET RESTAURANT BY ID
        Restaurant result = service.getRestaurantById(id);

        System.out.println("\n--- Restaurant Details ---");
        System.out.println("ID: " + result.getRestaurantID());
        System.out.println("Name: " + result.getName());
        System.out.println("Cuisine: " + result.getCuisine());
        System.out.println("City: " + result.getCity());
        System.out.println("Capacity: " + result.getCapacityPerHour());

        // 3. UPDATE RESTAURANT
        result.setName("Updated Restaurant");
        result.setCuisine("Chinese");
        result.setCity("Coimbatore");
        result.setCapacityPerHour(20);

        service.updateRestaurant(result);

        // 4. GET ALL RESTAURANTS
        System.out.println("\n--- All Restaurants ---");

        for (Restaurant r : service.getAllRestaurants()) {
            System.out.println(
                r.getRestaurantID() + " | " +
                r.getName() + " | " +
                r.getCuisine() + " | " +
                r.getCity()
            );
        }

        // 5. DELETE TEST RESTAURANT
        service.deleteRestaurant(id);

        System.out.println("\nRestaurant CRUD testing completed!");
    }
}
