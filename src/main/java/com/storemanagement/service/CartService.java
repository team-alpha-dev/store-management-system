package com.storemanagement.service;

import com.storemanagement.model.OrderItem;
import com.storemanagement.model.Product;
import com.storemanagement.repository.CartRepository;
import com.storemanagement.repository.ProductRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static com.storemanagement.util.Validators.validateLoadedCart;

public class CartService extends AbstractService {

    private final Map<String, OrderItem> cartItems;
    private final ProductRepository productRepository;
    private final CartRepository cartRepository;

    public CartService(ProductRepository productRepository, CartRepository cartRepository) {
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
        this.cartItems = cartRepository.load();
        validateLoadedCart(cartItems,productRepository);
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
        if (cartItems.containsKey(productCode)) {
            OrderItem existingItem = cartItems.get(productCode);
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
        } else {
            OrderItem newItem = new OrderItem(productCode, product.getName(), quantity, (long) product.getPrice());
            cartItems.put(productCode, newItem);
        }

        cartRepository.save(new ArrayList<>(cartItems.values()));
    }

    public void updateItemQuantity(String productCode, int quantity) {
        if (quantity < 0) {
            System.err.println("Quantity cannot be negative.");
            return;
        }

        if (!cartItems.containsKey(productCode)) {
            System.err.println("Product not found in cart.");
            return;
        }

        if (quantity == 0) {
            removeItemFromCart(productCode);
        } else {
            cartItems.get(productCode).setQuantity(quantity);
            cartRepository.save(new ArrayList<>(cartItems.values()));
        }
    }

    public void removeItemFromCart(String productCode) {
        if (cartItems.containsKey(productCode)) {
            cartItems.remove(productCode);
            cartRepository.save(new ArrayList<>(cartItems.values()));
        }
    }

    public List<OrderItem> getCartItems() {
        return new ArrayList<>(cartItems.values());
    }

    public double getTotalAmount() {
        return cartItems.values().stream()
                .mapToDouble(item -> item.getUnitPrice() * item.getQuantity())
                .sum();
    }

    public void clearCart() {
        cartItems.clear();
        cartRepository.save(new ArrayList<>(cartItems.values()));
    }
}