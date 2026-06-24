package com.storemanagement.repository;

import com.storemanagement.model.OrderItem;
import com.storemanagement.util.FileUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CartRepository {
    private static final String CART_DATA_FILE = "data/cart.json";

    public void save(List<OrderItem> items) {
        try {
            FileUtils.writeToFile(CART_DATA_FILE, items);
            System.out.println("Cart saved successfully to " + CART_DATA_FILE);
        } catch (Exception e) {
            System.err.println("Error saving cart: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Map<String, OrderItem> load() {
        Map<String, OrderItem> cartItems = new HashMap<>();
        try {
            List<OrderItem> loadedItems = FileUtils.readListFromFile(CART_DATA_FILE, OrderItem.class);
            if (loadedItems != null) {
                for (OrderItem item : loadedItems) {
                    cartItems.put(item.getProductId(), item);
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading cart or file not found: " + e.getMessage());
        }
        return cartItems;
    }
}