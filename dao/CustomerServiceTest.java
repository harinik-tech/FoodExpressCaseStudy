
package dao;

import entity.Customer;
import java.util.List;

public class CustomerServiceTest {

    public static void main(String[] args) {

        ICustomerService service = new CustomerServiceImpl();

        System.out.println("===== CUSTOMER CRUD TESTING =====");

        // 1. ADD CUSTOMER
        Customer newCustomer = new Customer(
            0,
            "Test",
            "Customer",
            "9000000001",
            "Chennai"
        );

        service.addCustomer(newCustomer);

        int customerId = newCustomer.getCustomerID();

        System.out.println("Generated Customer ID: " + customerId);

        // 2. GET CUSTOMER BY ID
        System.out.println("\n--- GET CUSTOMER BY ID ---");

        Customer customer = service.getCustomerById(customerId);

        if (customer != null) {
            System.out.println("Name: " + customer.getFullName());
            System.out.println("Phone: " + customer.getPhone());
            System.out.println("Address: " + customer.getAddress());
        }

        // 3. GET ALL CUSTOMERS
        System.out.println("\n--- GET ALL CUSTOMERS ---");

        List<Customer> customers = service.getAllCustomers();

        for (Customer c : customers) {
            System.out.println(
                c.getCustomerID() + " | " +
                c.getFullName() + " | " +
                c.getPhone() + " | " +
                c.getAddress()
            );
        }

        // 4. UPDATE CUSTOMER
        System.out.println("\n--- UPDATE CUSTOMER ---");

        customer.setFirstName("Updated");
        customer.setLastName("Customer");
        customer.setAddress("Coimbatore");

        service.updateCustomer(customer);

        // Verify update
        Customer updated = service.getCustomerById(customerId);

        System.out.println("Updated Name: " + updated.getFullName());
        System.out.println("Updated Address: " + updated.getAddress());

        // 5. DELETE CUSTOMER
        System.out.println("\n--- DELETE CUSTOMER ---");

        service.deleteCustomer(customerId);

        // Verify deletion
        Customer deleted = service.getCustomerById(customerId);

        if (deleted == null) {
            System.out.println("Customer deletion verified!");
        }

        System.out.println("\n===== TESTING COMPLETED =====");
    }
}
