
package dao;

import entity.Customer;
import java.util.List;

public interface ICustomerService {

    Customer getCustomerById(int customerId);

    List<Customer> getAllCustomers();

    void addCustomer(Customer customerData);

    void updateCustomer(Customer customerData);

    void deleteCustomer(int customerId);
}
