
import java.util.*;

public class Inventory {

    private HashMap<String, Item> items = new HashMap<>();

    public void addItem(Item item) {
        items.put(item.getItemCode(), item);
        System.out.println("Item added successfully!");
    }

    public void displayItems() {
        System.out.printf("%-10s %-15s %-10s %-10s%n",
                "Code", "Name", "Price", "Quantity");

        for (Item item : items.values()) {
            item.display();
        }
    }

    public void sortByName() {
        List<Item> list = new ArrayList<>(items.values());

        list.sort(Comparator.comparing(Item::getName));

        for (Item item : list) {
            item.display();
        }
    }

    public void sortByPrice() {
        List<Item> list = new ArrayList<>(items.values());

        list.sort(Comparator.comparingDouble(Item::getPrice));

        for (Item item : list) {
            item.display();
        }
    }

    public void sortByQuantity() {
        List<Item> list = new ArrayList<>(items.values());

        list.sort(Comparator.comparingInt(Item::getQuantity));

        for (Item item : list) {
            item.display();
        }
    }

    public void lowStockReport() {
        boolean found = false;

        System.out.println("Low Stock Items:");

        for (Item item : items.values()) {
            if (item.getQuantity() < 5) {
                item.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No low stock items found.");
        }
    }
}
