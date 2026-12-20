package dao;

import entity.Delivery;
import entity.Order;
import entity.Rider;
import java.time.LocalDateTime;

public class DeliveryServiceTest {

    public static void main(String[] args) {

        IDeliveryService service = new DeliveryServiceImpl();

        // Create Order
        Order order = new Order();
        order.setOrderID(1);

        // Create Rider
        Rider rider = new Rider();
        rider.setRiderID(1);

        // ADD DELIVERY
        System.out.println("\n--- ADD DELIVERY ---");

        Delivery delivery = new Delivery(
                0,
                order,
                rider,
                LocalDateTime.now(),
                "PENDING"
        );

        service.addDelivery(delivery);

        int deliveryId = delivery.getDeliveryID();

        // GET DELIVERY BY ID
        System.out.println("\n--- GET DELIVERY BY ID ---");

        Delivery found = service.getDeliveryById(deliveryId);

        if (found != null) {
            System.out.println(found);
        }

        // UPDATE DELIVERY
        System.out.println("\n--- UPDATE DELIVERY ---");

        delivery.setDeliveryStatus("IN_TRANSIT");
        service.updateDelivery(delivery);

        // VERIFY UPDATE
        Delivery updated = service.getDeliveryById(deliveryId);

        if (updated != null) {
            System.out.println(updated);
        }

        // GET ALL DELIVERIES
        System.out.println("\n--- GET ALL DELIVERIES ---");

        for (Delivery d : service.getAllDeliveries()) {
            System.out.println(d);
        }

        // DELETE DELIVERY
        System.out.println("\n--- DELETE DELIVERY ---");

        service.deleteDelivery(deliveryId);

        // VERIFY DELETE
        System.out.println("\n--- VERIFY DELETE ---");

        Delivery deleted = service.getDeliveryById(deliveryId);

        if (deleted == null) {
            System.out.println("Delivery deleted successfully!");
        } else {
            System.out.println("Delivery still exists!");
        }
    }
}