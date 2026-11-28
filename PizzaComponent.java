//Can be removed? Everything checks for pizzaComponent itemType instead?

public class PizzaComponent extends MenuItem{
    private String componentType;

    public PizzaComponent(String id, String itemType, int size, double price, String componentType) {
        super(id, itemType, size, price);
        this.componentType = componentType;
    }
}
