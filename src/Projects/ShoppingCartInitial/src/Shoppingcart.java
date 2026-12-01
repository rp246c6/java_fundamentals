package src;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Map<String, Item> items;

    public ShoppingCart() {
        items = new HashMap<>();
    }

    public void addItem(String itemName, double price, int quantity) {
        
        if(itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be null or empty");
        }

        if(price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }

        if(quantity <=0 ) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        
        Item existingItem = items.get(itemName);
        if (existingItem != null) {
            existingItem.quantity += quantity;
        } else {
            items.put(itemName, new Item(itemName, price, quantity));
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Item item : items.values()) {
            total += item.price * item.quantity;
        }
        return total;
    }

    private class Item {
        String name;
        double price;
        int quantity;

        public Item(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }
    }
}
