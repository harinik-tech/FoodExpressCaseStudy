
package dao;

import entity.MenuItem;
import java.util.List;

public interface IMenuItemService {

    MenuItem getMenuItemById(int menuItemId);

    List<MenuItem> getAllMenuItems();

    void addMenuItem(MenuItem menuItemData);

    void updateMenuItem(MenuItem menuItemData);

    void deleteMenuItem(int menuItemId);
}
