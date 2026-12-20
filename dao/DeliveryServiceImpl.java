
package dao;

import entity.Delivery;
import entity.Order;
import entity.Rider;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryServiceImpl implements IDeliveryService {

    // 1. GET DELIVERY BY ID
    @Override
    public Delivery getDeliveryById(int deliveryId) {

        String sql = "SELECT * FROM Delivery WHERE DeliveryID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deliveryId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapDelivery(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving delivery!");
            e.printStackTrace();
        }

        return null;
    }


    // 2. GET ALL DELIVERIES
    @Override
    public List<Delivery> getAllDeliveries() {

        List<Delivery> deliveries = new ArrayList<>();

        String sql = "SELECT * FROM Delivery";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                deliveries.add(mapDelivery(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving all deliveries!");
            e.printStackTrace();
        }

        return deliveries;
    }


    // 3. ADD DELIVERY
    @Override
    public void addDelivery(Delivery deliveryData) {

        if (deliveryData.getOrder() == null ||
            deliveryData.getRider() == null) {
            throw new IllegalArgumentException(
                "Order and Rider must be assigned!"
            );
        }

        String sql = "INSERT INTO Delivery "
                   + "(OrderID, RiderID, DeliveryDate, DeliveryStatus) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, deliveryData.getOrder().getOrderID());
            ps.setInt(2, deliveryData.getRider().getRiderID());

            if (deliveryData.getDeliveryDate() != null) {
                ps.setTimestamp(3, Timestamp.valueOf(
                    deliveryData.getDeliveryDate()
                ));
            } else {
                ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(4, deliveryData.getDeliveryStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        deliveryData.setDeliveryID(rs.getInt(1));
                    }
                }

                System.out.println("Delivery added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding delivery!");
            e.printStackTrace();
        }
    }


    // 4. UPDATE DELIVERY
    @Override
    public void updateDelivery(Delivery deliveryData) {

        String sql = "UPDATE Delivery SET "
                   + "OrderID = ?, "
                   + "RiderID = ?, "
                   + "DeliveryDate = ?, "
                   + "DeliveryStatus = ? "
                   + "WHERE DeliveryID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deliveryData.getOrder().getOrderID());
            ps.setInt(2, deliveryData.getRider().getRiderID());

            if (deliveryData.getDeliveryDate() != null) {
                ps.setTimestamp(3, Timestamp.valueOf(
                    deliveryData.getDeliveryDate()
                ));
            } else {
                ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(4, deliveryData.getDeliveryStatus());
            ps.setInt(5, deliveryData.getDeliveryID());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Delivery updated successfully!");
            } else {
                System.out.println("Delivery not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating delivery!");
            e.printStackTrace();
        }
    }


    // 5. DELETE DELIVERY
    @Override
    public void deleteDelivery(int deliveryId) {

        String sql = "DELETE FROM Delivery WHERE DeliveryID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deliveryId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Delivery deleted successfully!");
            } else {
                System.out.println("Delivery not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting delivery!");
            e.printStackTrace();
        }
    }


    // HELPER METHOD
    private Delivery mapDelivery(ResultSet rs) throws SQLException {

        Order order = new Order();
        order.setOrderID(rs.getInt("OrderID"));

        Rider rider = new Rider();
        rider.setRiderID(rs.getInt("RiderID"));

        Timestamp timestamp = rs.getTimestamp("DeliveryDate");

        return new Delivery(
            rs.getInt("DeliveryID"),
            order,
            rider,
            timestamp != null ? timestamp.toLocalDateTime() : null,
            rs.getString("DeliveryStatus")
        );
    }
}
