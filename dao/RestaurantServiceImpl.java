
package dao;

import entity.Restaurant;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestaurantServiceImpl implements IRestaurantService {

    // 1. GET RESTAURANT BY ID
    @Override
    public Restaurant getRestaurantById(int restaurantId) {

        String sql = "SELECT * FROM Restaurant WHERE RestaurantID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Restaurant restaurant = new Restaurant(
                        rs.getInt("RestaurantID"),
                        rs.getString("Name"),
                        rs.getInt("CapacityPerHour")
                    );

                    restaurant.setCuisine(rs.getString("Cuisine"));
                    restaurant.setCity(rs.getString("City"));

                    return restaurant;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching restaurant", e);
        }

        return null;
    }

    // 2. GET ALL RESTAURANTS
    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        String sql = "SELECT * FROM Restaurant";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Restaurant restaurant = new Restaurant(
                    rs.getInt("RestaurantID"),
                    rs.getString("Name"),
                    rs.getInt("CapacityPerHour")
                );

                restaurant.setCuisine(rs.getString("Cuisine"));
                restaurant.setCity(rs.getString("City"));

                restaurants.add(restaurant);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching restaurants", e);
        }

        return restaurants;
    }

    // 3. ADD RESTAURANT
    @Override
    public void addRestaurant(Restaurant restaurantData) {

        String sql = "INSERT INTO Restaurant "
                   + "(Name, Cuisine, City, CapacityPerHour) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, restaurantData.getName());
            ps.setString(2, restaurantData.getCuisine());
            ps.setString(3, restaurantData.getCity());
            ps.setInt(4, restaurantData.getCapacityPerHour());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    restaurantData.setRestaurantID(rs.getInt(1));
                }
            }

            System.out.println("Restaurant added successfully!");

        } catch (SQLException e) {
            throw new RuntimeException("Error adding restaurant", e);
        }
    }

    // 4. UPDATE RESTAURANT
    @Override
    public void updateRestaurant(Restaurant restaurantData) {

        String sql = "UPDATE Restaurant SET Name = ?, "
                   + "Cuisine = ?, City = ?, CapacityPerHour = ? "
                   + "WHERE RestaurantID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, restaurantData.getName());
            ps.setString(2, restaurantData.getCuisine());
            ps.setString(3, restaurantData.getCity());
            ps.setInt(4, restaurantData.getCapacityPerHour());
            ps.setInt(5, restaurantData.getRestaurantID());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Restaurant updated successfully!");
            } else {
                System.out.println("Restaurant not found!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating restaurant", e);
        }
    }

    // 5. DELETE RESTAURANT
    @Override
    public void deleteRestaurant(int restaurantId) {

        String sql = "DELETE FROM Restaurant WHERE RestaurantID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, restaurantId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Restaurant deleted successfully!");
            } else {
                System.out.println("Restaurant not found!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting restaurant", e);
        }
    }
}
