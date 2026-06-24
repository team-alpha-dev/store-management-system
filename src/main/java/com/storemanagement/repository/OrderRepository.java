package com.storemanagement.repository;

import com.storemanagement.model.Order;
import com.storemanagement.util.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrderRepository {

    private static final String FILE_PATH = "data/orders.json";

    // 🟢 اصلاح اساسی: جلوگیری از null بودن و ساخت یک ArrayList قابل تغییر (Mutable)
    public List<Order> findAll() {
        List<Order> orders = FileUtils.readListFromFile(FILE_PATH, Order.class);
        return orders != null ? new ArrayList<>(orders) : new ArrayList<>();
    }

    public void save(Order order) {
        List<Order> orders = findAll(); // اکنون کاملاً امن است و هیچگاه null نیست

        boolean exists = orders.stream()
                .anyMatch(o -> o.getId().equals(order.getId()));

        if (!exists) {
            order.recalculateTotalAmount();
            orders.add(order); // بدون مشکل فاکتور جدید به لیست قبلی‌ها اضافه می‌شود
            FileUtils.writeToFile(FILE_PATH, orders); // کل لیست ذخیره می‌شود
            System.out.println("Order with ID " + order.getId() + " saved successfully.");
        } else {
            System.out.println("Order with ID " + order.getId() + " already exists.");
        }
    }

    public Optional<Order> findById(String id) {
        return findAll()
                .stream()
                .filter(order -> order.getId().equals(id))
                .findFirst();
    }

    public List<Order> findByCustomerId(String customerId) {
        return findAll()
                .stream()
                .filter(order -> order.getCustomerId().equals(customerId))
                .collect(Collectors.toList());
    }

    public void deleteById(String id) {
        List<Order> orders = findAll();
        boolean removed = orders.removeIf(order -> order.getId().equals(id));

        if (removed) {
            FileUtils.writeToFile(FILE_PATH, orders);
            System.out.println("Order with ID " + id + " deleted successfully.");
        } else {
            System.out.println("Order with ID " + id + " not found for deletion.");
        }
    }

    public boolean update(Order updatedOrder) {
        List<Order> orders = findAll();

        Optional<Order> existingOrder = orders.stream()
                .filter(order -> order.getId().equals(updatedOrder.getId()))
                .findFirst();

        if (existingOrder.isPresent()) {
            Order orderToUpdate = existingOrder.get();

            orderToUpdate.setCustomerId(updatedOrder.getCustomerId());
            orderToUpdate.setOrderDate(updatedOrder.getOrderDate());
            orderToUpdate.setTotalAmount(updatedOrder.getTotalAmount());
            orderToUpdate.setItems(updatedOrder.getItems());
            orderToUpdate.recalculateTotalAmount();

            FileUtils.writeToFile(FILE_PATH, orders);
            System.out.println("Order with ID " + updatedOrder.getId() + " updated successfully.");
            return true;
        } else {
            System.out.println("Order with ID " + updatedOrder.getId() + " not found for update.");
            return false;
        }
    }
}