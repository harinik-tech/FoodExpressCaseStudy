
package dao;

import entity.Payment;
import entity.Order;
import java.time.LocalDateTime;

public class PaymentServiceTest {

    public static void main(String[] args) {

        IPaymentService service = new PaymentServiceImpl();

        // CREATE ORDER
        Order order = new Order();
        order.setOrderID(1);

        // ADD PAYMENT
        System.out.println("\n--- ADD PAYMENT ---");

        Payment payment = new Payment(
                0,
                order,
                LocalDateTime.now(),
                160.00,
                "UPI",
                "PENDING"
        );

        service.addPayment(payment);

        int paymentId = payment.getPaymentID();

        // GET PAYMENT BY ID
        System.out.println("\n--- GET PAYMENT BY ID ---");

        Payment found = service.getPaymentById(paymentId);

        if (found != null) {
            System.out.println(found);
        }

        // UPDATE PAYMENT
        System.out.println("\n--- UPDATE PAYMENT ---");

        payment.setPaymentStatus("PAID");
        payment.setPaymentMethod("CARD");

        service.updatePayment(payment);

        // VERIFY UPDATE
        Payment updated = service.getPaymentById(paymentId);

        if (updated != null) {
            System.out.println(updated);
        }

        // GET ALL PAYMENTS
        System.out.println("\n--- GET ALL PAYMENTS ---");

        for (Payment p : service.getAllPayments()) {
            System.out.println(p);
        }

        // DELETE PAYMENT
        System.out.println("\n--- DELETE PAYMENT ---");

        service.deletePayment(paymentId);

        // VERIFY DELETE
        System.out.println("\n--- VERIFY DELETE ---");

        Payment deleted = service.getPaymentById(paymentId);

        if (deleted == null) {
            System.out.println("Payment deleted successfully!");
        } else {
            System.out.println("Payment still exists!");
        }
    }
}
