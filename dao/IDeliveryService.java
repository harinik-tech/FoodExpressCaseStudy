
package dao;

import entity.Delivery;
import java.util.List;

public interface IDeliveryService {

    Delivery getDeliveryById(int deliveryId);

    List<Delivery> getAllDeliveries();

    void addDelivery(Delivery deliveryData);

    void updateDelivery(Delivery deliveryData);

    void deleteDelivery(int deliveryId);
}
