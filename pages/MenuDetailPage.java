package pages;

import elements.MenuItem;
import elements.Order;

import java.util.HashSet;

/**
 * The page for menus where you can add items to an order.
 * @author Maryn Wallace
 */
public class MenuDetailPage extends Page{
    private HashSet<MenuItem> menuItems;

    public MenuDetailPage(HashSet<MenuItem> menuItems) {
        this.menuItems = menuItems;
    }

    public MenuDetailPage() {

    }

    /**
     * Adds an item to the current order. If there is no current order, a new order is created first.
     * @param item to be added.
     */
    public void addToOrder(MenuItem item) {
        if(CheckoutPage.getOrder() == null) {
            CheckoutPage.setOrder(new Order());
        }
        if(item.checkInStock(1)) {
            CheckoutPage.getOrder().addItem(item);
            item.updateStock(-1);
        }
    }

    /**
     * Checks if the item is included in the current order and, if so, removes it.
     * @param item to be removed.
     */
    public void removeFromOrder(MenuItem item) {
        if(CheckoutPage.getOrder() != null && CheckoutPage.getOrder().contains(item)) {
            CheckoutPage.getOrder().removeItem(item);
            item.updateStock(1);
        }
    }
}
