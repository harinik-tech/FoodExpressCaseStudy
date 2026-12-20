
package app;
import dao.IOrderService;
import dao.OrderServiceImpl;
import dao.ICustomerService;
import dao.CustomerServiceImpl;
import dao.IRestaurantService;
import dao.RestaurantServiceImpl;
import dao.IMenuItemService;
import dao.MenuItemServiceImpl;
import dao.IDeliveryService;
import dao.DeliveryServiceImpl;
import entity.Delivery;
import entity.Rider;
import dao.IRiderService;
import dao.RiderServiceImpl;
import entity.Order;
import entity.OrderItem;
import entity.Customer;
import entity.Restaurant;
import entity.MenuItem;
import dao.IPaymentService;
import dao.PaymentServiceImpl;
import entity.Payment;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class FoodExpressApp {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("       FOOD EXPRESS SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Customer Management");
            System.out.println("2. Restaurant Management");
            System.out.println("3. Menu Item Management");
            System.out.println("4. Rider Management");
            System.out.println("5. Order Management");
            System.out.println("6. Delivery Management");
            System.out.println("7. Payment Management");
            System.out.println("0. Exit");
            System.out.println("=================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

            case 1:
    customerMenu();
    break;
                    case 2:
        restaurantMenu();
        break;

                case 3:
    menuItemMenu();
    break;

               case 4:
    riderMenu();
    break;


               case 5:
    orderMenu();
    break;

                case 6:
    deliveryMenu();
    break;
               
                case 7:
    paymentMenu();
    break;

                case 0:
                    System.out.println("Thank you for using FoodExpress!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }

    // CUSTOMER MANAGEMENT
    private static void customerMenu() {

        ICustomerService service = new CustomerServiceImpl();

        int choice;

        do {
            System.out.println("\n====== CUSTOMER MANAGEMENT ======");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customer By ID");
            System.out.println("3. View All Customers");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("0. Back to Main Menu");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                   String firstName = readString("Enter First Name: ");

                    String lastName = readString("Enter Last Name: ");

                    String phone = readString("Enter Phone: ");

                    String address = readString("Enter Address: ");

                    Customer newCustomer = new Customer(
                            0, firstName, lastName, phone, address
                    );

                    service.addCustomer(newCustomer);
                    break;

                case 2:
                    int searchId = readPositiveInt("Enter Customer ID: ");

                    Customer customer = service.getCustomerById(searchId);

                    if (customer != null) {
                        System.out.println(customer);
                    } else {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 3:
                    List<Customer> customers = service.getAllCustomers();

                    for (Customer c : customers) {
                        System.out.println(c);
                    }
                    break;

                case 4:
                    int updateId = readPositiveInt("Enter Customer ID: ");

                    String updatedFirst = readString("Enter First Name: ");
                    String updatedLast = readString("Enter Last Name: ");
                    String updatedPhone = readString("Enter Phone: ");
                    String updatedAddress = readString("Enter Address: ");

                    Customer updatedCustomer = new Customer(
                            updateId,
                            updatedFirst,
                            updatedLast,
                            updatedPhone,
                            updatedAddress
                    );

                    service.updateCustomer(updatedCustomer);
                    break;

                case 5:
                int deleteId = readPositiveInt("Enter Customer ID: ");
                    service.deleteCustomer(deleteId);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

public static void restaurantMenu() {

    IRestaurantService service = new RestaurantServiceImpl();

    while (true) {

        System.out.println("\n=================================");
        System.out.println("       RESTAURANT MANAGEMENT");
        System.out.println("=================================");
        System.out.println("1. Add Restaurant");
        System.out.println("2. View Restaurant by ID");
        System.out.println("3. View All Restaurants");
        System.out.println("4. Update Restaurant");
        System.out.println("5. Delete Restaurant");
        System.out.println("0. Back to Main Menu");
        System.out.println("=================================");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1:
                System.out.print("Enter Restaurant Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Cuisine: ");
                String cuisine = sc.nextLine();

                System.out.print("Enter City: ");
                String city = sc.nextLine();

                int capacity = readPositiveInt("Enter Capacity Per Hour: ");

                Restaurant newRestaurant =
                    new Restaurant(0, name, capacity);

                newRestaurant.setCuisine(cuisine);
                newRestaurant.setCity(city);

                service.addRestaurant(newRestaurant);

                System.out.println("Restaurant added successfully!");
                break;

            case 2:
                int searchId = readPositiveInt("Enter Restaurant ID: ");

                Restaurant restaurant =
                    service.getRestaurantById(searchId);

                if (restaurant != null) {
                    System.out.println("Restaurant ID: " +
                        restaurant.getRestaurantID());
                    System.out.println("Name: " +
                        restaurant.getName());
                    System.out.println("Cuisine: " +
                        restaurant.getCuisine());
                    System.out.println("City: " +
                        restaurant.getCity());
                    System.out.println("Capacity: " +
                        restaurant.getCapacityPerHour());
                } else {
                    System.out.println("Restaurant not found!");
                }
                break;

            case 3:
                List<Restaurant> restaurants =
                    service.getAllRestaurants();

                if (restaurants.isEmpty()) {
                    System.out.println("No restaurants found!");
                } else {
                    for (Restaurant r : restaurants) {
                        System.out.println("\n--------------------");
                        System.out.println("ID: " +
                            r.getRestaurantID());
                        System.out.println("Name: " +
                            r.getName());
                        System.out.println("Cuisine: " +
                            r.getCuisine());
                        System.out.println("City: " +
                            r.getCity());
                        System.out.println("Capacity: " +
                            r.getCapacityPerHour());
                    }
                }
                break;

            case 4:
                int updateId =
    readPositiveInt("Enter Menu Item ID to Update: ");

                System.out.print("Enter New Name: ");
                String updatedName = sc.nextLine();

                System.out.print("Enter New Cuisine: ");
                String updatedCuisine = sc.nextLine();

                System.out.print("Enter New City: ");
                String updatedCity = sc.nextLine();

               int updatedCapacity =
    readPositiveInt("Enter New Capacity Per Hour: ");

                Restaurant updatedRestaurant =
                    new Restaurant(updateId, updatedName, updatedCapacity);

                updatedRestaurant.setCuisine(updatedCuisine);
                updatedRestaurant.setCity(updatedCity);

                service.updateRestaurant(updatedRestaurant);

                System.out.println("Restaurant updated successfully!");
                break;

            case 5:
                int deleteId =
                    readPositiveInt("Enter Restaurant ID to Delete: ");

                service.deleteRestaurant(deleteId);

                System.out.println("Restaurant deleted successfully!");
                break;

            case 0:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

public static void menuItemMenu() {

    IMenuItemService service = new MenuItemServiceImpl();

    while (true) {

        System.out.println("\n=================================");
        System.out.println("       MENU ITEM MANAGEMENT");
        System.out.println("=================================");
        System.out.println("1. Add Menu Item");
        System.out.println("2. View Menu Item by ID");
        System.out.println("3. View All Menu Items");
        System.out.println("4. Update Menu Item");
        System.out.println("5. Delete Menu Item");
        System.out.println("0. Back to Main Menu");
        System.out.println("=================================");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1: {
                int restaurantID = readPositiveInt("Enter Restaurant ID: ");

                System.out.print("Enter Item Name: ");
                String itemName = sc.nextLine();

               double price = readPrice("Enter Price: ");

                MenuItem newItem =
                    new MenuItem(0, restaurantID, itemName, price);

                service.addMenuItem(newItem);

                System.out.println("Menu Item added successfully!");
                break;
            }

            case 2: {
                int searchId = readPositiveInt("Enter Rider ID: ");

                MenuItem item = service.getMenuItemById(searchId);

                if (item != null) {
                    System.out.println(item);
                } else {
                    System.out.println("Menu Item not found!");
                }
                break;
            }

            case 3: {
                List<MenuItem> items = service.getAllMenuItems();

                if (items.isEmpty()) {
                    System.out.println("No Menu Items found!");
                } else {
                    for (MenuItem item : items) {
                        System.out.println(item);
                    }
                }
                break;
            }

            case 4: {
                int updateId =
                    readPositiveInt("Enter Menu Item ID to Update: ");

                System.out.print("Enter New Item Name: ");
                String updatedName = sc.nextLine();

                int restaurantID =
                    readPositiveInt("Enter Restaurant ID: ");

                System.out.print("Enter New Price: ");
                double updatedPrice =
                    readPrice("Enter New Price: ");

                MenuItem updatedItem =
                    new MenuItem(updateId, restaurantID,
                                 updatedName, updatedPrice);

                service.updateMenuItem(updatedItem);

                System.out.println("Menu Item updated successfully!");
                break;
            }

            case 5: {
                int deleteId =
                    readPositiveInt("Enter Menu Item ID to Delete: ");

                service.deleteMenuItem(deleteId);

                System.out.println("Menu Item deleted successfully!");
                break;
            }

            case 0:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

public static void riderMenu() {

    IRiderService service = new RiderServiceImpl();

    while (true) {

        System.out.println("\n=================================");
        System.out.println("        RIDER MANAGEMENT");
        System.out.println("=================================");
        System.out.println("1. Add Rider");
        System.out.println("2. View Rider by ID");
        System.out.println("3. View All Riders");
        System.out.println("4. Update Rider");
        System.out.println("5. Delete Rider");
        System.out.println("0. Back to Main Menu");
        System.out.println("=================================");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1: {
                System.out.print("Enter First Name: ");
                String firstName = sc.nextLine();

                System.out.print("Enter Last Name: ");
                String lastName = sc.nextLine();

                System.out.print("Enter Phone: ");
                String phone = sc.nextLine();

                System.out.print("Enter Vehicle Type: ");
                String vehicleType = sc.nextLine();

                System.out.print("Enter Status (AVAILABLE/OFFLINE): ");
                String status = sc.nextLine();

                Rider newRider = new Rider(
                    0, firstName, lastName,
                    phone, vehicleType, status
                );

                service.addRider(newRider);

                System.out.println("Rider added successfully!");
                break;
            }

            case 2: {
                int searchId = readPositiveInt("Enter Rider ID: ");

                Rider rider = service.getRiderById(searchId);

                if (rider != null) {
                    System.out.println("\nRider ID: " + rider.getRiderID());
                    System.out.println("First Name: " + rider.getFirstName());
                    System.out.println("Last Name: " + rider.getLastName());
                    System.out.println("Phone: " + rider.getPhone());
                    System.out.println("Vehicle: " + rider.getVehicleType());
                    System.out.println("Status: " + rider.getStatus());
                } else {
                    System.out.println("Rider not found!");
                }
                break;
            }

            case 3: {
                List<Rider> riders = service.getAllRiders();

                if (riders.isEmpty()) {
                    System.out.println("No riders found!");
                } else {
                    for (Rider r : riders) {
                        System.out.println("\n--------------------");
                        System.out.println("Rider ID: " + r.getRiderID());
                        System.out.println("Name: " +
                            r.getFirstName() + " " + r.getLastName());
                        System.out.println("Phone: " + r.getPhone());
                        System.out.println("Vehicle: " + r.getVehicleType());
                        System.out.println("Status: " + r.getStatus());
                    }
                }
                break;
            }

            case 4: {
                int updateId =
                    readPositiveInt("Enter Rider ID to Update: ");

                System.out.print("Enter New First Name: ");
                String firstName = sc.nextLine();

                System.out.print("Enter New Last Name: ");
                String lastName = sc.nextLine();

                System.out.print("Enter New Phone: ");
                String phone = sc.nextLine();

                System.out.print("Enter New Vehicle Type: ");
                String vehicleType = sc.nextLine();

                System.out.print("Enter New Status (AVAILABLE/OFFLINE): ");
                String status = sc.nextLine();

                Rider updatedRider = new Rider(
                    updateId, firstName, lastName,
                    phone, vehicleType, status
                );

                service.updateRider(updatedRider);

                System.out.println("Rider updated successfully!");
                break;
            }

            case 5: {
                int deleteId =
                    readPositiveInt("Enter Rider ID to Delete: ");

                service.deleteRider(deleteId);

                System.out.println("Rider deleted successfully!");
                break;
            }

            case 0:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

public static void orderMenu() {

    IOrderService orderService = new OrderServiceImpl();

    ICustomerService customerService = new CustomerServiceImpl();
    IRestaurantService restaurantService = new RestaurantServiceImpl();
    IMenuItemService menuItemService = new MenuItemServiceImpl();

    while (true) {

        System.out.println("\n=================================");
        System.out.println("         ORDER MANAGEMENT");
        System.out.println("=================================");
        System.out.println("1. Add Order");
        System.out.println("2. View Order by ID");
        System.out.println("3. View All Orders");
        System.out.println("4. Update Order Status");
        System.out.println("5. Delete Order");
        System.out.println("0. Back to Main Menu");
        System.out.println("=================================");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1: {

                int customerId =
                    readPositiveInt("Enter Customer ID: ");

                Customer customer =
                    customerService.getCustomerById(customerId);

                if (customer == null) {
                    System.out.println("Customer not found!");
                    break;
                }

                int restaurantId =
                    readPositiveInt("Enter Restaurant ID: ");

                Restaurant restaurant =
                    restaurantService.getRestaurantById(restaurantId);

                if (restaurant == null) {
                    System.out.println("Restaurant not found!");
                    break;
                }

                int itemId =
                    readPositiveInt("Enter Menu Item ID: ");

                MenuItem menuItem =
                    menuItemService.getMenuItemById(itemId);

                if (menuItem == null) {
                    System.out.println("Menu Item not found!");
                    break;
                }

                if (menuItem.getRestaurantID() != restaurantId) {
                    System.out.println(
                        "This menu item does not belong to the selected restaurant!"
                    );
                    break;
                }

                int quantity =
                    readPositiveInt("Enter Quantity: ");

                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than zero!");
                    break;
                }

                ArrayList<OrderItem> items = new ArrayList<>();

                OrderItem orderItem =
                    new OrderItem(0, menuItem, quantity);

                items.add(orderItem);

                Order newOrder =
                    new Order(0, customer, restaurant, items);

                orderService.addOrder(newOrder);

                System.out.println("Order added successfully!");
                System.out.println(
                    "Total Amount: " + newOrder.calculateTotal()
                );

                break;
            }

            case 2: {

                int searchId =
                    readPositiveInt("Enter Order ID: ");

                Order order =
                    orderService.getOrderById(searchId);

                if (order != null) {
                    System.out.println("\n" + order);
                    System.out.println("Customer ID: " +
                        order.getCustomer().getCustomerID());
                    System.out.println("Restaurant ID: " +
                        order.getRestaurant().getRestaurantID());
                } else {
                    System.out.println("Order not found!");
                }

                break;
            }

            case 3: {

                List<Order> orders =
                    orderService.getAllOrders();

                if (orders.isEmpty()) {
                    System.out.println("No orders found!");
                } else {
                    for (Order o : orders) {
                        System.out.println("\n--------------------");
                        System.out.println(o);
                        System.out.println("Customer ID: " +
                            o.getCustomer().getCustomerID());
                        System.out.println("Restaurant ID: " +
                            o.getRestaurant().getRestaurantID());
                    }
                }

                break;
            }

            case 4: {

                int updateId =
                    readPositiveInt("Enter Order ID to Update: ");

                Order existingOrder =
                    orderService.getOrderById(updateId);

                if (existingOrder == null) {
                    System.out.println("Order not found!");
                    break;
                }

                System.out.print(
                    "Enter New Status (PLACED/CONFIRMED/DELIVERED/CANCELLED): "
                );

                String newStatus = sc.nextLine();

                existingOrder.setStatus(newStatus);

                orderService.updateOrder(existingOrder);

                System.out.println("Order status updated successfully!");

                break;
            }

            case 5: {

                int deleteId =
                    readPositiveInt("Enter Order ID to Delete: ");

                Order existingOrder =
                    orderService.getOrderById(deleteId);

                if (existingOrder == null) {
                    System.out.println("Order not found!");
                    break;
                }

                orderService.deleteOrder(deleteId);

                System.out.println("Order deleted successfully!");

                break;
            }

            case 0:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}
private static void deliveryMenu() {

    IDeliveryService deliveryService = new DeliveryServiceImpl();
    IOrderService orderService = new OrderServiceImpl();
    IRiderService riderService = new RiderServiceImpl();

    while (true) {

        System.out.println("\n===== DELIVERY MANAGEMENT =====");
        System.out.println("1. Add Delivery");
        System.out.println("2. View Delivery by ID");
        System.out.println("3. View All Deliveries");
        System.out.println("4. Update Delivery");
        System.out.println("5. Delete Delivery");
        System.out.println("0. Back to Main Menu");

        int choice = readPositiveInt("Enter your choice: ");

        switch (choice) {

            case 1:
                try {
                    int orderID = readPositiveInt("Enter Order ID: ");
                    int riderID = readPositiveInt("Enter Rider ID: ");

                    Order order = orderService.getOrderById(orderID);
                    Rider rider = riderService.getRiderById(riderID);

                    if (order == null) {
                        System.out.println("Order not found!");
                        break;
                    }

                    if (rider == null) {
                        System.out.println("Rider not found!");
                        break;
                    }

                    Delivery delivery = new Delivery(
                            0,
                            order,
                            rider,
                            LocalDateTime.now(),
                            "PENDING"
                    );

                    deliveryService.addDelivery(delivery);

                    System.out.println("Delivery added successfully!");

                } catch (Exception e) {
                    System.out.println("Error adding delivery: " + e.getMessage());
                }
                break;

            case 2:
                try {
                    int deliveryID = readPositiveInt("Enter Delivery ID: ");

                    Delivery delivery =
                            deliveryService.getDeliveryById(deliveryID);

                    if (delivery != null) {
                        System.out.println(delivery);
                    } else {
                        System.out.println("Delivery not found!");
                    }

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 3:
                try {
                    System.out.println("\n--- ALL DELIVERIES ---");

                    for (Delivery delivery :
                            deliveryService.getAllDeliveries()) {
                        System.out.println(delivery);
                    }

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 4:
                try {
                    int deliveryID =
                            readPositiveInt("Enter Delivery ID to update: ");

                    Delivery existing =
                            deliveryService.getDeliveryById(deliveryID);

                    if (existing == null) {
                        System.out.println("Delivery not found!");
                        break;
                    }

                    System.out.println("Current Status: "
                            + existing.getDeliveryStatus());

                    System.out.println("1. PENDING");
                    System.out.println("2. PICKED_UP");
                    System.out.println("3. DELIVERED");
                    System.out.println("4. CANCELLED");

                    int statusChoice =
                            readPositiveInt("Select new status: ");

                    String status = null;

switch (statusChoice) {
    case 1:
        status = "PENDING";
        break;
    case 2:
        status = "COMPLETED";
        break;
    case 3:
        status = "FAILED";
        break;
    case 4:
        status = "REFUNDED";
        break;
    default:
        System.out.println("Invalid status choice!");
        break;
}

if (status == null) {
    break;
}

                    existing.setDeliveryStatus(status);
                    deliveryService.updateDelivery(existing);

                    System.out.println("Delivery updated successfully!");

                } catch (Exception e) {
                    System.out.println("Error updating delivery: "
                            + e.getMessage());
                }
                break;

            case 5:
                try {
                    int deliveryID =
                            readPositiveInt("Enter Delivery ID to delete: ");

                    Delivery existing =
                            deliveryService.getDeliveryById(deliveryID);

                    if (existing == null) {
                        System.out.println("Delivery not found!");
                        break;
                    }

                    deliveryService.deleteDelivery(deliveryID);

                    System.out.println("Delivery deleted successfully!");

                } catch (Exception e) {
                    System.out.println("Error deleting delivery: "
                            + e.getMessage());
                }
                break;

            case 0:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}

private static void paymentMenu() {

    IPaymentService paymentService = new PaymentServiceImpl();
    IOrderService orderService = new OrderServiceImpl();

    while (true) {

        System.out.println("\n===== PAYMENT MANAGEMENT =====");
        System.out.println("1. Add Payment");
        System.out.println("2. View Payment by ID");
        System.out.println("3. View All Payments");
        System.out.println("4. Update Payment");
        System.out.println("5. Delete Payment");
        System.out.println("0. Back to Main Menu");

        int choice = readInt("Enter your choice: ");

        switch (choice) {

            case 1:
                try {
                    int orderID = readPositiveInt("Enter Order ID: ");

                    Order order = orderService.getOrderById(orderID);

                    if (order == null) {
                        System.out.println("Order not found!");
                        break;
                    }

                    System.out.println("Order Total: "
                            + order.calculateTotal());

                    String method = null;

System.out.println("\nSelect Payment Method:");
System.out.println("1. UPI");
System.out.println("2. CARD");
System.out.println("3. CASH");

int methodChoice = readPositiveInt("Enter payment method: ");

switch (methodChoice) {
    case 1:
        method = "UPI";
        break;
    case 2:
        method = "CARD";
        break;
    case 3:
        method = "CASH";
        break;
    default:
        System.out.println("Invalid payment method!");
        break;
}

if (method == null) {
    break;
}
                    Payment payment = new Payment(
        0,
        order,
        LocalDateTime.now(),
        order.calculateTotal(),
        method,
        "PENDING"
);

                    paymentService.addPayment(payment);

                    System.out.println("Payment added successfully!");

                } catch (Exception e) {
                    System.out.println("Error adding payment: "
                            + e.getMessage());
                }
                break;

            case 2:
                try {
                    int paymentID =
                            readPositiveInt("Enter Payment ID: ");

                    Payment payment =
                            paymentService.getPaymentById(paymentID);

                    if (payment != null) {
                        System.out.println(payment);
                    } else {
                        System.out.println("Payment not found!");
                    }

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 3:
                try {
                    System.out.println("\n--- ALL PAYMENTS ---");

                    for (Payment payment :
                            paymentService.getAllPayments()) {
                        System.out.println(payment);
                    }

                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
                break;

            case 4:
                try {
                    int paymentID =
                            readPositiveInt("Enter Payment ID to update: ");

                    Payment existing =
                            paymentService.getPaymentById(paymentID);

                    if (existing == null) {
                        System.out.println("Payment not found!");
                        break;
                    }

                    System.out.println("Current Status: "
                            + existing.getPaymentStatus());

                    System.out.println("\nSelect New Payment Status:");
                    System.out.println("1. PENDING");
                    System.out.println("2. COMPLETED");
                    System.out.println("3. FAILED");
                    System.out.println("4. REFUNDED");

                    int statusChoice =
                            readPositiveInt("Enter status choice: ");

                    String status = null;

switch (statusChoice) {
    case 1:
        status = "PENDING";
        break;
    case 2:
        status = "PICKED_UP";
        break;
    case 3:
        status = "DELIVERED";
        break;
    case 4:
        status = "CANCELLED";
        break;
    default:
        System.out.println("Invalid status choice!");
        break;
}

if (status == null) {
    break;
}

                    existing.setPaymentStatus(status);

                    paymentService.updatePayment(existing);

                    System.out.println("Payment updated successfully!");

                } catch (Exception e) {
                    System.out.println("Error updating payment: "
                            + e.getMessage());
                }
                break;

            case 5:
                try {
                    int paymentID =
                            readPositiveInt("Enter Payment ID to delete: ");

                    Payment existing =
                            paymentService.getPaymentById(paymentID);

                    if (existing == null) {
                        System.out.println("Payment not found!");
                        break;
                    }

                    paymentService.deletePayment(paymentID);

                    System.out.println("Payment deleted successfully!");

                } catch (Exception e) {
                    System.out.println("Error deleting payment: "
                            + e.getMessage());
                }
                break;

            case 0:
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}






    // READ INTEGER INPUT
    private static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
    // READ NON-EMPTY STRING
private static String readString(String message) {
    while (true) {
        System.out.print(message);
        String value = sc.nextLine().trim();

        if (!value.isEmpty()) {
            return value;
        }

        System.out.println("Input cannot be empty!");
    }
}

// READ POSITIVE INTEGER
private static int readPositiveInt(String message) {
    while (true) {
        int value = readInt(message);

        if (value > 0) {
            return value;
        }

        System.out.println("Enter a number greater than zero!");
    }
}

// READ VALID PRICE
private static double readPrice(String message) {
    while (true) {
        System.out.print(message);

        try {
            double price = Double.parseDouble(sc.nextLine());

            if (Double.isFinite(price) && price >= 0) {
                return price;
            }

            System.out.println("Price cannot be negative!");
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid price!");
        }
    }
}
}

