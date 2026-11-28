import databases.Databases;

public class MenuItem {
    private String id;
    private String itemType;
    private int size;
    private double price;

    public MenuItem(String id, String itemType, int size, double price) {
        this.id = id;
        this.itemType = itemType;
        this.size = size;
        this.price = price;
    }

    public String getItemType() {
        return itemType;
    }

    public boolean checkInStock(int toRemove) {
        return Databases.checkInStock(this.id, toRemove);
    }

    public void updateStock(int modifier) {
        Databases.updateStock(this.id, modifier);
    }
}
