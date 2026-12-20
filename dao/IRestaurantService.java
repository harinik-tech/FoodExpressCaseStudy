
package dao;

import entity.Restaurant;
import java.util.List;

public interface IRestaurantService {

    Restaurant getRestaurantById(int restaurantId);

    List<Restaurant> getAllRestaurants();

    void addRestaurant(Restaurant restaurantData);

    void updateRestaurant(Restaurant restaurantData);

    void deleteRestaurant(int restaurantId);
}
