package elements;

import databases.Databases;

/**
 * The class for items on the menu.
 * @author Maryn Wallace
 */
public class MenuItem {
    private String name;
    private String itemType;
    private double price;

    public MenuItem(String name, String itemType, double price) {
        this.name = name;
        this.itemType = itemType;
        this.price = price;
    }

    public MenuItem(String name, String itemType) {
        this.itemType = itemType;
        this.name = name;
        this.price = 0.00;
    }

    /**
     * Returns the name of the menu item.
     * @return the name of the menu item.
     */
    public String getName() {
        return name;
    }

    /**
     * returns the item type of the menu item.
     * @return the item type of the menu item.
     */
    public String getItemType() {
        return itemType;
    }

    /**
     * returns the price of the menu item.
     * @return the price of the menu item.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Sets the price of the menu item.
     * @param price to be set to.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Checks if the inventory has at least the given amount of the menu item.
     * @param amount the amount to check.
     * @return whether the inventory has the given amount of the menu item.
     */
    public boolean checkInStock(int amount) {
        return Databases.checkInStock(this.name, amount);
    }

    /**
     * Updates the inventory with the given modifier.
     * @param modifier to add to the inventory. This parameter may be positive or negative.
     */
    public void updateStock(int modifier) {
        Databases.updateStock(this.name, modifier);
    }
}
