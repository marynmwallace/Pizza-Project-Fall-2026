import java.util.ArrayList;

public class Order {
    private int id;
    private Customer customer;
    private Employee employee;
    private ArrayList<Pizza> pizzas = new ArrayList<>();
    private ArrayList<MenuItem> sides = new ArrayList<>();
    private ArrayList<MenuItem> drinks = new ArrayList<>();
    private String address;
    private final double TAX_1 = 0.05;
    private final double TAX_2 = 0.08;
    private final double[] TAXES = {TAX_1, TAX_2};
    private final double PROCESSING_FEE = 0.10;
    private double deliveryFee;
    private double total;

    public Order(Customer customer, Employee employee) {
        this.customer = customer;
        this.employee = employee;
        id = (int) Math.round(Math.random() * 1000000); //6-digit number
    }

    //Throw custom exception if PizzaComponent?
    public void addItem(MenuItem item) {
        switch(item.getItemType()) {
            case "pizza" -> pizzas.add((Pizza) item);
            case "side" -> sides.add(item);
            case "drink" -> drinks.add(item);
            default -> {
                break;
            }
        }
    }

    //Throw exception if not found?
    public void removeItem(MenuItem item) {
        switch(item.getItemType()) {
            case "pizza" -> pizzas.remove((Pizza) item);
            case "side" -> sides.remove(item);
            case "drink" -> drinks.remove(item);
            default -> {
                break;
            }
        }
    }

    public double calculateTax(int taxId, double base) {
        return TAXES[taxId - 1] * base;
    }

    //TODO: Actually implement this one
    public double calculateDeliveryFee(double base) {
        return 0;
    }

    //TODO: Implement this one too
    public double calculateTotal() {
        return 0;
    }

    //TODO: And this one
    public void printReceipt() {
        return;
    }
}
