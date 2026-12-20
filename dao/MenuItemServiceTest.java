
package dao;

import entity.MenuItem;

public class MenuItemServiceTest {

    public static void main(String[] args) {

        MenuItemServiceImpl service = new MenuItemServiceImpl();

        // 1. ADD MENU ITEM
        MenuItem item = new MenuItem(
            0, 1, "Test Pizza", 250.00
        );

        service.addMenuItem(item);

        int id = item.getItemID();

        System.out.println("\nGenerated Item ID: " + id);

        // 2. GET MENU ITEM BY ID
        MenuItem result = service.getMenuItemById(id);

        System.out.println("\n--- Menu Item Details ---");
        System.out.println(result);

        // 3. UPDATE MENU ITEM
        result.setItemName("Updated Pizza");
        result.setPrice(300.00);

        service.updateMenuItem(result);

        // 4. GET ALL MENU ITEMS
        System.out.println("\n--- All Menu Items ---");

        for (MenuItem menuItem : service.getAllMenuItems()) {
            System.out.println(menuItem);
        }

        // 5. DELETE MENU ITEM
        service.deleteMenuItem(id);

        System.out.println("\nMenuItem CRUD testing completed!");
    }
}
