package elements;//Can be removed? Everything checks for pizzaComponent itemType instead?

/**
 * The class for parts of a pizza: size, sauce, crust, and toppings.
 */
public class PizzaComponent extends MenuItem{
    private String componentType;

    public PizzaComponent(String id, String componentType) {
        super(id, "pizzaComponent");
        this.componentType = componentType;
    }

    /**
     * Returns the type of the component (size/sauce/crust/topping).
     * @return the component type.
     */
    public String getComponentType() {
        return componentType;
    }
}
