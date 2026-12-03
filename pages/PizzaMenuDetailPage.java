package pages;

import elements.Pizza;
import elements.PizzaComponent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/**
 * The page for the pizza customization menu.
 * @author Maryn Wallace
 */
public class PizzaMenuDetailPage extends MenuDetailPage{
    Pizza pizza;
    PizzaComponent size;
    PizzaComponent sauce;
    PizzaComponent crust;
    HashSet<PizzaComponent> currentToppings = new HashSet<>();

    ArrayList<PizzaComponent> availableSizes = new ArrayList<>();
    ArrayList<PizzaComponent> availableSauces = new ArrayList<>();
    ArrayList<PizzaComponent> availableCrusts = new ArrayList<>();
    ArrayList<PizzaComponent> availableToppings = new ArrayList<>();

    public PizzaMenuDetailPage() {
        initializeOptions();
    }

    /**
     * Initializes the list of available options for the pizzas.
     */
    private void initializeOptions() {
        availableSizes.add(new PizzaComponent("Small Pizza", "size"));
        availableSizes.add(new PizzaComponent("Medium Pizza", "size"));
        availableSizes.add(new PizzaComponent("Large Pizza", "size"));
        availableSizes.add(new PizzaComponent("Extra Large Pizza", "size"));

        availableSauces.add(new PizzaComponent("Marinara Sauce", "sauce"));
        availableSauces.add(new PizzaComponent("Alfredo Sauce", "sauce"));
        availableSauces.add(new PizzaComponent("Tomato Sauce", "sauce"));

        availableCrusts.add(new PizzaComponent("Regular Crust", "crust"));
        availableCrusts.add(new PizzaComponent("Thin Crust", "crust"));
        availableCrusts.add(new PizzaComponent("Cheese-Stuffed Crust", "crust"));

        availableToppings.add(new PizzaComponent("Marshmallow", "topping"));
        availableToppings.add(new PizzaComponent("Pepperoni", "topping"));
        availableToppings.add(new PizzaComponent("Extra Cheese", "topping"));
        availableToppings.add(new PizzaComponent("Mushrooms", "topping"));
        availableToppings.add(new PizzaComponent("Bell Peppers", "topping"));
        availableToppings.add(new PizzaComponent("Olives", "topping"));
        availableToppings.add(new PizzaComponent("Anchovies", "topping"));
        availableToppings.add(new PizzaComponent("Pineapple", "topping"));
    }

    /**
     * Allows the user to customize a preset pizza.
     * @param pizza to be customized.
     */
    public void customizeExistingPizza(Pizza pizza) {
        this.pizza = pizza;
        size = pizza.getSize();
        sauce = pizza.getSauce();
        crust = pizza.getCrust();
        currentToppings = pizza.getToppings();
    }

    /**
     * Allows the user to create their own custom pizza.
     */
    public void createNewPizza() {
        size = new PizzaComponent("Small Pizza", "size");
        sauce = availableSauces.get(0);
        crust = availableCrusts.get(0);
        pizza = new Pizza("Custom Pizza", size);
    }

    /**
     * Changes the size of the current pizza if it is not already the current size and updates the inventory accordingly.
     * @param newSize to be changed to.
     */
    public void changeSize(PizzaComponent newSize) {
        if(newSize.getComponentType().equals("size") && !size.getName().equals(newSize.getName())) {
            if(newSize.checkInStock(1)) {
                size.updateStock(1);
                size = newSize;
                pizza.setSize(size);
                newSize.updateStock(-1);
            }
        }
    }

    /**
     * Changes the sauce of the current pizza if it is not already the current sauce and updates the inventory accordingly.
     * @param newSauce to be changed to.
     */
    public void changeSauce(PizzaComponent newSauce) {
        if(newSauce.getComponentType().equals("sauce") && !sauce.getName().equals(newSauce.getName())) {
            if(newSauce.checkInStock(1)) {
                sauce.updateStock(1);
                sauce = newSauce;
                pizza.setSauce(sauce);
                newSauce.updateStock(-1);
            }
        }
    }

    /**
     * Changes the crust of the current pizza if it is not already the current crust and updates the inventory accordingly.
     * @param newCrust to be changed to.
     */
    public void changeCrust(PizzaComponent newCrust) {
        if(newCrust.getComponentType().equals("crust") && !crust.getName().equals(newCrust.getName())) {
            if(newCrust.checkInStock(1)) {
                sauce.updateStock(1);
                sauce = newCrust;
                pizza.setCrust(crust);
                newCrust.updateStock(-1);
            }
        }
    }

    /**
     * Adds a topping to the pizza if it is not already added to the pizza and there are not already 4 toppings on the pizza.
     * The inventory is updated accordingly.
     * @param topping to be added.
     * @return whether the addition was successful.
     */
    public boolean addTopping(PizzaComponent topping) {
        if(topping.getComponentType().equals("topping") && !currentToppings.contains(topping) && currentToppings.size() < 4) {
            if(topping.checkInStock(1)) {
                currentToppings.add(topping);
                pizza.addTopping(topping);
                topping.updateStock(-1);
                return true;
            }
        }
        return false;
    }

    /**
     * Removes the given topping if it is a part of the pizza and updates the inventory.
     * @param topping to be removed.
     */
    public void removeTopping(PizzaComponent topping) {
        if(currentToppings.contains(topping)) {
            currentToppings.remove(topping);
            pizza.removeTopping(topping);
            topping.updateStock(1);
        }
    }

    /**
     * If the pizza is a valid pizza, it is added to the order.
     * @return whether the addition was successful.
     */
    public boolean addPizzaToOrder() {
        if(pizza.isValid()) {
            addToOrder(pizza);
            return true;
        }
        return false;
    }
}
