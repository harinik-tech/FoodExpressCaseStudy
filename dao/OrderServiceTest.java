
package dao;

import entity.Order;
import entity.OrderItem;
import entity.Customer;
import entity.Restaurant;
import entity.MenuItem;

public class OrderServiceTest {

    public static void main(String[] args) {

        OrderServiceImpl service = new OrderServiceImpl();

        System.out.println("========== ORDER CRUD TESTING ==========");

        // 1. CREATE CUSTOMER
        Customer customer = new Customer();
        customer.setCustomerID(1);

        // 2. CREATE RESTAURANT
        Restaurant restaurant = new Restaurant();
        restaurant.setRestaurantID(1);

        // 3. CREATE MENU ITEM
        MenuItem menuItem = new MenuItem(
            1, 1, "Dosa", 80.00
        );

        // 4. CREATE ORDER ITEM
        OrderItem orderItem = new OrderItem(
            0, menuItem, 2
        );

        // 5. CREATE ORDER
        Order order = new Order();

        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.addItem(orderItem);
        order.setStatus("PLACED");


        // ADD ORDER
        System.out.println("\n--- ADD ORDER ---");

        service.addOrder(order);

        int orderId = order.getOrderID();

        if (orderId <= 0) {
            System.out.println("Order insertion failed!");
            return;
        }

        System.out.println("Generated Order ID: " + orderId);


        // GET ORDER BY ID
        System.out.println("\n--- GET ORDER BY ID ---");

        Order result = service.getOrderById(orderId);

        if (result != null) {

            System.out.println("Order ID: " + result.getOrderID());
            System.out.println("Customer ID: "
                    + result.getCustomer().getCustomerID());

            System.out.println("Restaurant ID: "
                    + result.getRestaurant().getRestaurantID());

            System.out.println("Status: " + result.getStatus());

            System.out.println("--- Order Items ---");

            for (OrderItem item : result.getItems()) {
                System.out.println(item);
            }

            System.out.println("Total Amount: "
                    + result.calculateTotal());

        } else {
            System.out.println("Order not found!");
            return;
        }


        // UPDATE ORDER
        System.out.println("\n--- UPDATE ORDER ---");

        result.getItems().get(0).setQuantity(3);
        result.setStatus("CONFIRMED");

        service.updateOrder(result);

        Order updatedOrder = service.getOrderById(orderId);

        if (updatedOrder != null) {

            System.out.println("Updated Status: "
                    + updatedOrder.getStatus());

            System.out.println("Updated Quantity: "
                    + updatedOrder.getItems().get(0).getQuantity());

            System.out.println("Updated Total: "
                    + updatedOrder.calculateTotal());
        }


        // GET ALL ORDERS
        System.out.println("\n--- GET ALL ORDERS ---");

        for (Order o : service.getAllOrders()) {

            System.out.println("-----------------------------");
            System.out.println("Order ID: " + o.getOrderID());
            System.out.println("Status: " + o.getStatus());
            System.out.println("Total: " + o.calculateTotal());

            for (OrderItem item : o.getItems()) {
                System.out.println(item);
            }
        }


        // DELETE ORDER
        System.out.println("\n--- DELETE ORDER ---");

        service.deleteOrder(orderId);

        Order deletedOrder = service.getOrderById(orderId);

        if (deletedOrder == null) {
            System.out.println("Order deletion verified!");
        } else {
            System.out.println("Order still exists!");
        }

        System.out.println(
            "\n========== ORDER CRUD TESTING COMPLETED =========="
        );
    }
}
