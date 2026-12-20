
package dao;

import entity.Rider;

public class RiderServiceTest {

    public static void main(String[] args) {

        RiderServiceImpl service = new RiderServiceImpl();

        System.out.println("========== RIDER CRUD TESTING ==========");

        // 1. ADD RIDER
        System.out.println("\n--- ADD RIDER ---");

        Rider rider = new Rider(
            0,
            "Arun",
            "Kumar",
            "9876543210",
            "Bike",
            "AVAILABLE"
        );

        service.addRider(rider);

        int id = rider.getRiderID();

        if (id <= 0) {
            System.out.println("Rider insertion failed!");
            return;
        }

        System.out.println("Rider added successfully!");
        System.out.println("Generated Rider ID: " + id);


        // 2. GET RIDER BY ID
        System.out.println("\n--- GET RIDER BY ID ---");

        Rider result = service.getRiderById(id);

        if (result != null) {

            System.out.println("Rider ID: " + result.getRiderID());
            System.out.println("First Name: " + result.getFirstName());
            System.out.println("Last Name: " + result.getLastName());
            System.out.println("Full Name: " + result.getFullName());
            System.out.println("Vehicle Type: " + result.getVehicleType());
            System.out.println("Status: " + result.getStatus());

        } else {

            System.out.println("Rider not found!");
            return;
        }


        // 3. UPDATE RIDER
        System.out.println("\n--- UPDATE RIDER ---");

        result.setVehicleType("Scooter");
        result.setStatus("OFFLINE");

        service.updateRider(result);

        // Verify update
        Rider updatedRider = service.getRiderById(id);

        if (updatedRider != null) {
            System.out.println("Updated Vehicle: "
                    + updatedRider.getVehicleType());

            System.out.println("Updated Status: "
                    + updatedRider.getStatus());
        }


        // 4. GET ALL RIDERS
        System.out.println("\n--- GET ALL RIDERS ---");

        for (Rider r : service.getAllRiders()) {

            System.out.println("-----------------------------");
            System.out.println("Rider ID: " + r.getRiderID());
            System.out.println("Name: " + r.getFullName());
            System.out.println("Vehicle: " + r.getVehicleType());
            System.out.println("Status: " + r.getStatus());
        }


        // 5. DELETE RIDER
        System.out.println("\n--- DELETE RIDER ---");

        service.deleteRider(id);

        // Verify deletion
        Rider deletedRider = service.getRiderById(id);

        if (deletedRider == null) {
            System.out.println("Rider deletion verified!");
        } else {
            System.out.println("Rider still exists!");
        }

        System.out.println("\n========== RIDER CRUD TESTING COMPLETED ==========");
    }
}
