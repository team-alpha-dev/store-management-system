package com.storemanagement.util;

import com.storemanagement.model.*;
import com.storemanagement.repository.ProductRepository;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class Validators {
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^09\\d{9}$");

    private Validators() {
    }

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isPositive(int value) {
        return value > 0;
    }

    public static boolean isPositive(long value) {
        return value > 0;
    }

    public static boolean isNonnegative(int value) {
        return value >= 0;
    }

    public static boolean isNonnegative(long value) {
        return value >= 0;
    }

    public static boolean isValidMobile(String mobile) {
        return mobile != null && MOBILE_PATTERN.matcher(mobile).matches();
    }

    public static void validateCategory(Category category) {
        if (category == null)
            throw new IllegalArgumentException("Category cannot be null");
        if (isNullOrEmpty(category.getId()))
            throw new IllegalArgumentException("Category id cannot be null or empty");
        if (isNullOrEmpty(category.getName()))
            throw new IllegalArgumentException("Category name cannot be null or empty");
    }

    public static void validateCustomer(Customer customer) {
        if (customer == null)
            throw new IllegalArgumentException("Customer cannot be null");
        if (isNullOrEmpty(customer.getId()))
            throw new IllegalArgumentException("Customer id cannot be null or empty");
        if (isNullOrEmpty(customer.getFirstName()) || isNullOrEmpty(customer.getLastName()))
            throw new IllegalArgumentException("Customer full name cannot be null or empty");
        if (!isValidMobile(customer.getMobile()))
            throw new IllegalArgumentException("Customer mobile is invalid");
    }

    public static void validateProduct(Product product) {
        if (product == null)
            throw new IllegalArgumentException("Product cannot be null");
        if (isNullOrEmpty(product.getCode()))
            throw new IllegalArgumentException("Product code cannot be null or empty");
        if (isNullOrEmpty(product.getName()))
            throw new IllegalArgumentException("Product name cannot be null or empty");
        if (!isNonnegative(product.getStock()))
            throw new IllegalArgumentException("Product stock cannot be negative");
        if (!isPositive(product.getPrice()))
            throw new IllegalArgumentException("Product price must be positive");
        if (isNullOrEmpty(product.getCategoryId()))
            throw new IllegalArgumentException("Product category id cannot be null or empty");
    }

    public static void validateOrder(Order order) {
        if (order == null)
            throw new IllegalArgumentException("Order cannot be null");
        if (isNullOrEmpty(order.getId()))
            throw new IllegalArgumentException("Order id cannot be null or empty");
        if (isNullOrEmpty(order.getCustomerId()))
            throw new IllegalArgumentException("Order customer id cannot be null or empty");
        if (isNullOrEmpty(order.getOrderDate()))
            throw new IllegalArgumentException("Order date cannot be null or empty");
        if (!isNonnegative(order.getTotalAmount()))
            throw new IllegalArgumentException("Order total amount cannot be negative");

        List<OrderItem> items = order.getItems();
        if (items == null || items.isEmpty())
            throw new IllegalArgumentException("Order must contain at least one item");
    }

    public static void validateLoadedCart(Map<String,OrderItem> cartItems, ProductRepository productRepository) {
        cartItems.entrySet().removeIf(entry -> {
            boolean exists = productRepository.findByCode(entry.getKey()).isPresent();
            if (!exists) {
                System.out.println("Product " + entry.getKey() + " not found in repository. Skipping.");
            }
            return !exists;
        });
    }

    public static void validateOrderItem(OrderItem orderItem) {
        if (orderItem == null)
            throw new IllegalArgumentException("OrderItem cannot be null");
        if (isNullOrEmpty(orderItem.getProductId()))
            throw new IllegalArgumentException("OrderItem product id cannot be null or empty");
        if (isNullOrEmpty(orderItem.getProductName()))
            throw new IllegalArgumentException("OrderItem product name cannot be null or empty");
        if (!isPositive(orderItem.getQuantity()))
            throw new IllegalArgumentException("OrderItem quantity must be positive");
        if (!isPositive(orderItem.getUnitPrice()))
            throw new IllegalArgumentException("OrderItem unit price must be positive");
        if (!isNonnegative(orderItem.getTotalPrice()))
            throw new IllegalArgumentException("OrderItem total price cannot be negative");
    }
}
