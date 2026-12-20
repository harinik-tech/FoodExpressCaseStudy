
package dao;

import entity.Payment;
import java.util.List;

public interface IPaymentService {

    Payment getPaymentById(int paymentId);

    List<Payment> getAllPayments();

    void addPayment(Payment paymentData);

    void updatePayment(Payment paymentData);

    void deletePayment(int paymentId);
}
