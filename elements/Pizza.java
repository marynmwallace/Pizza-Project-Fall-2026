package elements;

import java.util.HashSet;

/**
 * The class for the pizzas the customer can order and customize.
 * @author Maryn Wallace
 */
public class Pizza extends MenuItem{
    private PizzaComponent size;
    private PizzaComponent crust;
    private PizzaComponent sauce;
    private HashSet<PizzaComponent> toppings = new HashSet<>();

    public Pizza(String name, PizzaComponent size) {
        super(name, "pizza", 0.00);
        this.setPrice(calculatePrice(size)); //Java won't let me do this before the super constructor
    }

    /**
     * If the topping is not a part of the pizza already, the provided topping is added.
     * @param topping to be added.
     */
    public void addTopping(PizzaComponent topping) {
        if(!toppings.contains(topping)) {
            toppings.add(topping);
        }
    }

    /**
     * If the topping is a part of the pizza, the topping is removed.
     * @param topping to be removed.
     */
    public void removeTopping(PizzaComponent topping) {
        if(toppings.contains(topping)) {
            toppings.remove(topping);
        }
    }

    /**
     * Checks if the pizza has a valid size, crust, and sauce.
     * @return true if the pizza has a valid size, crust, and sauce.
     */
    public boolean isValid() {
        return (size != null) && (crust != null) && (sauce != null);
    }

    /**
     * Returns the size of the pizza.
     * @return the size of the pizza.
     */
    public PizzaComponent getSize() {
        return size;
    }

    /**
     * Sets the size of the pizza and updates the pizza's price.
     * @param size to be set to.
     */
    public void setSize(PizzaComponent size) {
        this.size = size;
        this.setPrice(calculatePrice(size));
    }

    /**
     * Returns the price of the pizza based on the pizza's size.
     * @param size to calculate with.
     * @return the price of the pizza.
     */
    private double calculatePrice(PizzaComponent size) {
        switch (size.getName()) {
            case "Small Pizza": return 6.99;
            case "Medium Pizza": return 10.99;
            case "Large Pizza": return 15.99;
            case "Extra Large Pizza": return 21.99;
            default: return 0.00;
        }
    }

    /**
     * Returns the crust of the pizza.
     * @return the crust of the pizza.
     */
    public PizzaComponent getCrust() {
        return crust;
    }

    /**
     * Sets the crust of the pizza.
     * @param newCrust to be set to.
     */
    public void setCrust(PizzaComponent newCrust) {
        crust = newCrust;
    }

    /**
     * Returns the sauce of the pizza.
     * @return the sauce of the pizza.
     */
    public PizzaComponent getSauce() {
        return sauce;
    }

    /**
     * Sets the sauce of the pizza.
     * @param newSauce to be set to.
     */
    public void setSauce(PizzaComponent newSauce) {
        sauce = newSauce;
    }

    /**
     * Returns the set of toppings of the pizza.
     * @return the set of toppings of the pizza.
     */
    public HashSet<PizzaComponent> getToppings() {
        return toppings;
    }
}
