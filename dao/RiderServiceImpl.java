
package dao;

import entity.Rider;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RiderServiceImpl implements IRiderService {

    // 1. GET RIDER BY ID
    @Override
    public Rider getRiderById(int riderId) {

        String sql = "SELECT * FROM Rider WHERE RiderID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, riderId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Rider(
                        rs.getInt("RiderID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Phone"),
                        rs.getString("VehicleType"),
                        rs.getString("Status")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving rider!");
            e.printStackTrace();
        }

        return null;
    }


    // 2. GET ALL RIDERS
    @Override
    public List<Rider> getAllRiders() {

        List<Rider> riders = new ArrayList<>();

        String sql = "SELECT * FROM Rider";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Rider rider = new Rider(
                    rs.getInt("RiderID"),
                    rs.getString("FirstName"),
                    rs.getString("LastName"),
                    rs.getString("Phone"),
                    rs.getString("VehicleType"),
                    rs.getString("Status")
                );

                riders.add(rider);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving all riders!");
            e.printStackTrace();
        }

        return riders;
    }


    // 3. ADD RIDER
    @Override
    public void addRider(Rider riderData) {

        String sql = "INSERT INTO Rider "
                   + "(FirstName, LastName, Phone, VehicleType, Status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, riderData.getFirstName());
            ps.setString(2, riderData.getLastName());
            ps.setString(3, riderData.getPhone());
            ps.setString(4, riderData.getVehicleType());
            ps.setString(5, riderData.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (rs.next()) {
                        riderData.setRiderID(rs.getInt(1));
                    }
                }

                System.out.println("Rider added successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error adding rider!");
            e.printStackTrace();
        }
    }


    // 4. UPDATE RIDER
    @Override
    public void updateRider(Rider riderData) {

        String sql = "UPDATE Rider SET "
                   + "FirstName = ?, "
                   + "LastName = ?, "
                   + "Phone = ?, "
                   + "VehicleType = ?, "
                   + "Status = ? "
                   + "WHERE RiderID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, riderData.getFirstName());
            ps.setString(2, riderData.getLastName());
            ps.setString(3, riderData.getPhone());
            ps.setString(4, riderData.getVehicleType());
            ps.setString(5, riderData.getStatus());
            ps.setInt(6, riderData.getRiderID());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Rider updated successfully!");
            } else {
                System.out.println("Rider not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating rider!");
            e.printStackTrace();
        }
    }


    // 5. DELETE RIDER
    @Override
    public void deleteRider(int riderId) {

        String sql = "DELETE FROM Rider WHERE RiderID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, riderId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Rider deleted successfully!");
            } else {
                System.out.println("Rider not found!");
            }

        } catch (SQLException e) {

            System.out.println(
                "Unable to delete rider. Rider may be associated with an order."
            );

            e.printStackTrace();
        }
    }
}
