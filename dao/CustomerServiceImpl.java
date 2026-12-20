
package dao;

import entity.Customer;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements ICustomerService {

    // 1. GET CUSTOMER BY ID
    @Override
    public Customer getCustomerById(int customerId) {

        String sql = "SELECT * FROM Customer WHERE CustomerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Customer(
                        rs.getInt("CustomerID"),
                        rs.getString("FirstName"),
                        rs.getString("LastName"),
                        rs.getString("Phone"),
                        rs.getString("Address")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching customer", e);
        }

        return null;
    }

    // 2. GET ALL CUSTOMERS
    @Override
    public List<Customer> getAllCustomers() {

        List<Customer> customers = new ArrayList<>();

        String sql = "SELECT * FROM Customer";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Customer customer = new Customer(
                    rs.getInt("CustomerID"),
                    rs.getString("FirstName"),
                    rs.getString("LastName"),
                    rs.getString("Phone"),
                    rs.getString("Address")
                );

                customers.add(customer);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error fetching customers", e);
        }

        return customers;
    }

    // 3. ADD CUSTOMER
    @Override
    public void addCustomer(Customer customerData) {

        String sql = "INSERT INTO Customer "
                   + "(FirstName, LastName, Phone, Address) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, customerData.getFirstName());
            ps.setString(2, customerData.getLastName());
            ps.setString(3, customerData.getPhone());
            ps.setString(4, customerData.getAddress());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    customerData.setCustomerID(rs.getInt(1));
                }
            }

            System.out.println("Customer added successfully!");

        } catch (SQLException e) {
            throw new RuntimeException("Error adding customer", e);
        }
    }

    // 4. UPDATE CUSTOMER
    @Override
    public void updateCustomer(Customer customerData) {

        String sql = "UPDATE Customer SET FirstName = ?, "
                   + "LastName = ?, Phone = ?, Address = ? "
                   + "WHERE CustomerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, customerData.getFirstName());
            ps.setString(2, customerData.getLastName());
            ps.setString(3, customerData.getPhone());
            ps.setString(4, customerData.getAddress());
            ps.setInt(5, customerData.getCustomerID());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer updated successfully!");
            } else {
                System.out.println("Customer not found!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error updating customer", e);
        }
    }

    // 5. DELETE CUSTOMER
    @Override
    public void deleteCustomer(int customerId) {

        String sql = "DELETE FROM Customer WHERE CustomerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Customer deleted successfully!");
            } else {
                System.out.println("Customer not found!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error deleting customer", e);
        }
    }
}
