
package dao;

import entity.MenuItem;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MenuItemServiceImpl implements IMenuItemService {

    // 1. Get Menu Item By ID
    @Override
    public MenuItem getMenuItemById(int menuItemId) {

        String sql = "SELECT * FROM MenuItem WHERE ItemID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, menuItemId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new MenuItem(
                        rs.getInt("ItemID"),
                        rs.getInt("RestaurantID"),
                        rs.getString("ItemName"),
                        rs.getDouble("Price")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving menu item", e);
        }

        return null;
    }

    // 2. Get All Menu Items
    @Override
    public List<MenuItem> getAllMenuItems() {

        List<MenuItem> menuItems = new ArrayList<>();

        String sql = "SELECT * FROM MenuItem";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MenuItem item = new MenuItem(
                    rs.getInt("ItemID"),
                    rs.getInt("RestaurantID"),
                    rs.getString("ItemName"),
                    rs.getDouble("Price")
                );

                menuItems.add(item);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving menu items", e);
        }

        return menuItems;
    }

    // 3. Add Menu Item
    @Override
    public void addMenuItem(MenuItem menuItemData) {

        String sql = "INSERT INTO MenuItem "
                + "(RestaurantID, ItemName, Price) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, menuItemData.getRestaurantID());
            ps.setString(2, menuItemData.getItemName());
            ps.setDouble(3, menuItemData.getPrice());

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    menuItemData.setItemID(keys.getInt(1));
                }
            }

            System.out.println("Menu item added successfully!");

        } catch (SQLException e) {
            throw new RuntimeException("Error adding menu item", e);
        }
    }

    // 4. Update Menu Item
    @Override
    public void updateMenuItem(MenuItem menuItemData) {

        String sql = "UPDATE MenuItem SET RestaurantID = ?, "
                + "ItemName = ?, Price = ? WHERE ItemID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, menuItemData.getRestaurantID());
            ps.setString(2, menuItemData.getItemName());
            ps.setDouble(3, menuItemData.getPrice());
            ps.setInt(4, menuItemData.getItemID());

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.out.println("Menu item not found!");
            } else {
                System.out.println("Menu item updated successfully!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating menu item", e);
        }
    }

    // 5. Delete Menu Item
    @Override
    public void deleteMenuItem(int menuItemId) {

        String sql = "DELETE FROM MenuItem WHERE ItemID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, menuItemId);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                System.out.println("Menu item not found!");
            } else {
                System.out.println("Menu item deleted successfully!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                "Error deleting menu item. It may be referenced by an order.",
                e
            );
        }
    }
}
