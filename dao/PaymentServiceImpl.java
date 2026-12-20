
package dao;

import entity.Payment;
import entity.Order;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentServiceImpl implements IPaymentService {

    // GET PAYMENT BY ID
    @Override
    public Payment getPaymentById(int paymentId) {

        String sql = "SELECT * FROM Payment WHERE PaymentID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapPayment(rs);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving payment!");
            e.printStackTrace();
        }

        return null;
    }

    // GET ALL PAYMENTS
    @Override
    public List<Payment> getAllPayments() {

        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT * FROM Payment";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                payments.add(mapPayment(rs));
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving all payments!");
            e.printStackTrace();
        }

        return payments;
    }

    // ADD PAYMENT
    @Override
    public void addPayment(Payment paymentData) {

        if (paymentData.getOrder() == null) {
            throw new IllegalArgumentException("Order must be assigned!");
        }

        String sql = "INSERT INTO Payment " +
                "(OrderID, PaymentDate, Amount, PaymentMethod, PaymentStatus) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, paymentData.getOrder().getOrderID());

            if (paymentData.getPaymentDate() != null) {
                ps.setTimestamp(2,
                        Timestamp.valueOf(paymentData.getPaymentDate()));
            } else {
                ps.setTimestamp(2,
                        new Timestamp(System.currentTimeMillis()));
            }

            ps.setDouble(3, paymentData.getAmount());
            ps.setString(4, paymentData.getPaymentMethod());
            ps.setString(5, paymentData.getPaymentStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        paymentData.setPaymentID(rs.getInt(1));
                    }
                }

                System.out.println("Payment added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding payment!");
            e.printStackTrace();
        }
    }

    // UPDATE PAYMENT
    @Override
    public void updatePayment(Payment paymentData) {

        if (paymentData.getOrder() == null) {
            throw new IllegalArgumentException("Order must be assigned!");
        }

        String sql = "UPDATE Payment SET OrderID = ?, PaymentDate = ?, " +
                "Amount = ?, PaymentMethod = ?, PaymentStatus = ? " +
                "WHERE PaymentID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentData.getOrder().getOrderID());

            if (paymentData.getPaymentDate() != null) {
                ps.setTimestamp(2,
                        Timestamp.valueOf(paymentData.getPaymentDate()));
            } else {
                ps.setTimestamp(2,
                        new Timestamp(System.currentTimeMillis()));
            }

            ps.setDouble(3, paymentData.getAmount());
            ps.setString(4, paymentData.getPaymentMethod());
            ps.setString(5, paymentData.getPaymentStatus());
            ps.setInt(6, paymentData.getPaymentID());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment updated successfully!");
            } else {
                System.out.println("Payment not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating payment!");
            e.printStackTrace();
        }
    }

    // DELETE PAYMENT
    @Override
    public void deletePayment(int paymentId) {

        String sql = "DELETE FROM Payment WHERE PaymentID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, paymentId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Payment deleted successfully!");
            } else {
                System.out.println("Payment not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting payment!");
            e.printStackTrace();
        }
    }

    // MAP RESULT SET TO PAYMENT OBJECT
    private Payment mapPayment(ResultSet rs) throws SQLException {

        Order order = new Order();
        order.setOrderID(rs.getInt("OrderID"));

        Timestamp timestamp = rs.getTimestamp("PaymentDate");

        return new Payment(
                rs.getInt("PaymentID"),
                order,
                timestamp != null ? timestamp.toLocalDateTime() : null,
                rs.getDouble("Amount"),
                rs.getString("PaymentMethod"),
                rs.getString("PaymentStatus")
        );
    }
}

