
package dao;

import entity.Order;
import entity.OrderItem;
import entity.Customer;
import entity.Restaurant;
import entity.Rider;
import entity.MenuItem;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderServiceImpl implements IOrderService {

    // Helper: Load order items for an order
    private void loadOrderItems(Connection con, Order order)
            throws SQLException {

        String sql = "SELECT oi.OrderItemID, oi.Quantity, "
                   + "m.ItemID, m.ItemName, m.Price "
                   + "FROM OrderItem oi "
                   + "JOIN MenuItem m ON oi.ItemID = m.ItemID "
                   + "WHERE oi.OrderID = ?";

        List<OrderItem> items = new ArrayList<>();

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, order.getOrderID());

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    MenuItem menuItem = new MenuItem(
                        rs.getInt("ItemID"),
                        rs.getInt("ItemID"),
                        rs.getString("ItemName"),
                        rs.getDouble("Price")
                    );

                    OrderItem item = new OrderItem(
                        rs.getInt("OrderItemID"),
                        menuItem,
                        rs.getInt("Quantity")
                    );

                    items.add(item);
                }
            }
        }

        if (!items.isEmpty()) {
            order.setItems(items);
        }
    }


    // Helper: Insert order items
    private void insertOrderItems(
            Connection con, int orderId, List<OrderItem> items)
            throws SQLException {

        String sql = "INSERT INTO OrderItem "
                   + "(OrderID, ItemID, Quantity) "
                   + "VALUES (?, ?, ?)";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            for (OrderItem item : items) {

                if (item.getMenuItem() == null) {
                    throw new IllegalArgumentException(
                        "Menu item cannot be null"
                    );
                }

                ps.setInt(1, orderId);
                ps.setInt(2, item.getMenuItem().getItemID());
                ps.setInt(3, item.getQuantity());

                ps.addBatch();
            }

            ps.executeBatch();
        }
    }


    // 1. GET ORDER BY ID
    @Override
    public Order getOrderById(int orderId) {

        String sql = "SELECT * FROM `Order` WHERE OrderID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, orderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Order order = new Order();

                    order.setOrderID(rs.getInt("OrderID"));
                    order.setStatus(rs.getString("Status"));

                    Customer customer = new Customer();
                    customer.setCustomerID(rs.getInt("CustomerID"));
                    order.setCustomer(customer);

                    Restaurant restaurant = new Restaurant();
                    restaurant.setRestaurantID(
                        rs.getInt("RestaurantID")
                    );
                    order.setRestaurant(restaurant);

                    int riderId = rs.getInt("RiderID");

                    if (!rs.wasNull()) {
                        Rider rider = new Rider();
                        rider.setRiderID(riderId);
                        order.setRider(rider);
                    }

                    loadOrderItems(con, order);

                    return order;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving order!");
            e.printStackTrace();
        }

        return null;
    }


    // 2. GET ALL ORDERS
    @Override
    public List<Order> getAllOrders() {

        List<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM `Order`";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Order order = new Order();

                order.setOrderID(rs.getInt("OrderID"));
                order.setStatus(rs.getString("Status"));

                Customer customer = new Customer();
                customer.setCustomerID(rs.getInt("CustomerID"));
                order.setCustomer(customer);

                Restaurant restaurant = new Restaurant();
                restaurant.setRestaurantID(
                    rs.getInt("RestaurantID")
                );
                order.setRestaurant(restaurant);

                int riderId = rs.getInt("RiderID");

                if (!rs.wasNull()) {
                    Rider rider = new Rider();
                    rider.setRiderID(riderId);
                    order.setRider(rider);
                }

                loadOrderItems(con, order);

                orders.add(order);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving all orders!");
            e.printStackTrace();
        }

        return orders;
    }


    // 3. ADD ORDER
    @Override
    public void addOrder(Order orderData) {

        if (orderData.getCustomer() == null ||
            orderData.getRestaurant() == null ||
            orderData.getItems() == null ||
            orderData.getItems().isEmpty()) {

            throw new IllegalArgumentException(
                "Customer, Restaurant and Order Items are required!"
            );
        }

        String sql = "INSERT INTO `Order` "
                   + "(CustomerID, RestaurantID, RiderID, "
                   + "OrderDate, Status, TotalAmount) "
                   + "VALUES (?, ?, ?, NOW(), ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1,
                    orderData.getCustomer().getCustomerID());

                ps.setInt(2,
                    orderData.getRestaurant().getRestaurantID());

                if (orderData.getRider() != null) {
                    ps.setInt(3,
                        orderData.getRider().getRiderID());
                } else {
                    ps.setNull(3, Types.INTEGER);
                }

                ps.setString(4, orderData.getStatus());
                ps.setDouble(5, orderData.calculateTotal());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        int orderId = rs.getInt(1);
                        orderData.setOrderID(orderId);

                        insertOrderItems(
                            con, orderId, orderData.getItems()
                        );
                    } else {
                        throw new SQLException(
                            "Order ID was not generated."
                        );
                    }
                }

                con.commit();

                System.out.println("Order added successfully!");
            }

        } catch (Exception e) {
            System.out.println("Error adding order!");
            e.printStackTrace();
        }
    }


    // 4. UPDATE ORDER
    @Override
    public void updateOrder(Order orderData) {

        if (orderData.getCustomer() == null ||
            orderData.getRestaurant() == null ||
            orderData.getItems() == null ||
            orderData.getItems().isEmpty()) {

            throw new IllegalArgumentException(
                "Customer, Restaurant and Order Items are required!"
            );
        }

        String sql = "UPDATE `Order` SET "
                   + "CustomerID = ?, "
                   + "RestaurantID = ?, "
                   + "RiderID = ?, "
                   + "Status = ?, "
                   + "TotalAmount = ? "
                   + "WHERE OrderID = ?";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1,
                    orderData.getCustomer().getCustomerID());

                ps.setInt(2,
                    orderData.getRestaurant().getRestaurantID());

                if (orderData.getRider() != null) {
                    ps.setInt(3,
                        orderData.getRider().getRiderID());
                } else {
                    ps.setNull(3, Types.INTEGER);
                }

                ps.setString(4, orderData.getStatus());
                ps.setDouble(5, orderData.calculateTotal());
                ps.setInt(6, orderData.getOrderID());

                int rows = ps.executeUpdate();

                if (rows == 0) {
                    con.rollback();
                    System.out.println("Order not found!");
                    return;
                }
            }

            // Replace existing order items
            String deleteSql =
                "DELETE FROM OrderItem WHERE OrderID = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(deleteSql)) {

                ps.setInt(1, orderData.getOrderID());
                ps.executeUpdate();
            }

            insertOrderItems(
                con,
                orderData.getOrderID(),
                orderData.getItems()
            );

            con.commit();

            System.out.println("Order updated successfully!");

        } catch (Exception e) {
            System.out.println("Error updating order!");
            e.printStackTrace();
        }
    }


    // 5. DELETE ORDER
    @Override
    public void deleteOrder(int orderId) {

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            // Delete child records first
            String itemSql =
                "DELETE FROM OrderItem WHERE OrderID = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(itemSql)) {

                ps.setInt(1, orderId);
                ps.executeUpdate();
            }

            // Delete parent order
            String orderSql =
                "DELETE FROM `Order` WHERE OrderID = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(orderSql)) {

                ps.setInt(1, orderId);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    con.commit();
                    System.out.println("Order deleted successfully!");
                } else {
                    con.rollback();
                    System.out.println("Order not found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error deleting order!");
            e.printStackTrace();
        }
    }
}
