import java.util.HashSet;

public class Pizza extends MenuItem{
    private PizzaComponent crust;
    private PizzaComponent sauce;
    private HashSet<PizzaComponent> toppings = new HashSet<>();

    public Pizza(String id, String itemType, int size, double price) {
        super(id, itemType, size, price);
    }

    public void changeCrust(PizzaComponent newCrust) {
        crust = newCrust;
    }

    public void changeSauce(PizzaComponent newSauce) {
        sauce = newSauce;
    }

    public void addTopping(PizzaComponent topping) {
        if(toppings.contains(topping)) {
            return;
        }
        else {
            toppings.add(topping);
        }
    }

    public void removeTopping(PizzaComponent topping) {
        if(!toppings.contains(topping)) {
            return;
        }
        else {
            toppings.remove(topping);
        }
    }

    public boolean isValid() {
        return (crust != null) && (sauce != null);
    }
}
