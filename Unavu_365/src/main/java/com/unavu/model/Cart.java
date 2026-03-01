package com.unavu.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Cart {

    // Key = itemId, Value = CartItem
    private Map<Integer, CartItem> items;

    public Cart() {
        this.items = new HashMap<>();
    }

    // Add item to cart
    public void addItem(CartItem item) {
        int item_id = item.getItem_id();

        if (items.containsKey(item_id)) {
        	
        	
            CartItem existingItem = items.get(item_id);

            int oldQty = existingItem.getQuantity();
            int newQty = item.getQuantity();

            existingItem.setQuantity(oldQty + newQty);
        } else {
            items.put(item_id, item);
        }
    }

    // Update quantity
    public void updateItem(int itemId, int quantity) {
        if (items.containsKey(itemId)) {
            if (quantity <= 0) {
                items.remove(itemId);
            } else {
                items.get(itemId).setQuantity(quantity);
            }
        }
    }

    // Remove item completely
    public void removeItem(int itemId) {
        items.remove(itemId);
    }

    // Get all cart items
    public Collection<CartItem> getItems() {
        return items.values();
    }

    // Clear cart
    public void clear() {
        items.clear();
    }

    // Calculate total price
    public double getTotalPrice() {
        double total = 0.0;

        for (CartItem item : items.values()) {
            total += item.getPrice() * item.getQuantity();
        }

        return total;
    }

    // Check if cart is empty
    public boolean isEmpty() {
        return items.isEmpty();
    }
}
