package com.storemanagement.service;

import com.storemanagement.model.OrderItem;
import com.storemanagement.model.Product;
import com.storemanagement.repository.ProductRepository;
import com.storemanagement.util.FileUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class CartService extends AbstractService {

    private Map<String, OrderItem> cartItems;
    private ProductRepository productRepository;
    private static final String CART_DATA_FILE = "data/cart.json";

    public CartService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.cartItems = new HashMap<>();
        loadCart();
    }

    public void addItemToCart(String productCode, int quantity) {
        if (quantity <= 0) {
            System.err.println("Quantity must be positive.");
            return;
        }

        Optional<Product> productOptional = productRepository.findByCode(productCode);
        if (!productOptional.isPresent()) {
            System.err.println("Product with code " + productCode + " not found.");
            return;
        }

        Product product = productOptional.get();
        String productName = product.getName();
        long price = (long) product.getPrice();

        if (cartItems.containsKey(productCode)) {
            OrderItem existingItem = cartItems.get(productCode);
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            System.out.println("Updated quantity for " + productName + ". New quantity: " + existingItem.getQuantity());
        } else {
            OrderItem newItem = new OrderItem(productCode, productName, quantity, price);
            cartItems.put(productCode, newItem);
            System.out.println("Added " + quantity + " of " + productName + " to the cart.");
        }
        saveCart();
    }

    public void updateItemQuantity(String productCode, int quantity) {
        if (quantity < 0) {
            System.err.println("Quantity cannot be negative.");
            return;
        }

        if (cartItems.containsKey(productCode)) {
            OrderItem item = cartItems.get(productCode);
            if (quantity == 0) {
                removeItemFromCart(productCode);
            } else {
                item.setQuantity(quantity);
                System.out.println("Updated quantity for " + item.getProductName() + " to " + quantity);
                saveCart();
            }
        } else {
            System.err.println("Product with code " + productCode + " not found in the cart.");
        }
    }

    public void removeItemFromCart(String productCode) {
        if (cartItems.containsKey(productCode)) {
            OrderItem removedItem = cartItems.remove(productCode);
            System.out.println("Removed " + removedItem.getProductName() + " from the cart.");
            saveCart();
        } else {
            System.err.println("Product with code " + productCode + " not found in the cart.");
        }
    }

    public List<OrderItem> getCartItems() {
        return new ArrayList<>(cartItems.values());
    }

    public double getTotalAmount() {
        double total = 0.0;
        for (OrderItem item : cartItems.values()) {
            total += item.getUnitPrice() * item.getQuantity();
        }
        return total;
    }

    public void clearCart() {
        cartItems.clear();
        System.out.println("Cart has been cleared.");
        saveCart();
    }

    private void saveCart() {
        try {
            FileUtils.writeToFile(CART_DATA_FILE, new ArrayList<>(cartItems.values()));
            System.out.println("Cart saved successfully to " + CART_DATA_FILE);
        } catch (Exception e) {
            System.err.println("Error saving cart: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadCart() {
        try {
            List<OrderItem> loadedItems = FileUtils.readListFromFile(CART_DATA_FILE, OrderItem.class);
            if (loadedItems != null) {
                for (OrderItem item : loadedItems) {
                    if (productRepository.findByCode(item.getProductId()).isPresent()) {
                        cartItems.put(item.getProductId(), item);
                    } else {
                        System.out.println("Product " + item.getProductId() + " not found in repository during cart load. Skipping.");
                    }
                }
                System.out.println("Cart loaded successfully from " + CART_DATA_FILE);
            }
        } catch (Exception e) {
            System.err.println("Error loading cart or file not found: " + e.getMessage());
        }
    }
}
