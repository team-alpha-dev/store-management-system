package com.storemanagement.service;

import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;
import com.storemanagement.repository.OrderRepository;
import com.storemanagement.util.Validators;

import java.util.List;
import java.util.Optional;

public class OrderService extends AbstractService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void createOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        Validators.validateOrder(order);
        orderRepository.save(order);
        notifyObservers();
    }

    public void addItemToOrder(String orderId, OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("OrderItem cannot be null");
        }
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        order.addItem(item);
        orderRepository.update(order);
        notifyObservers();
    }

    public void removeItemFromOrder(String orderId, OrderItem item) {
        if (item == null) {
            throw new IllegalArgumentException("OrderItem cannot be null");
        }
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));

        order.getItems().remove(item);
        order.recalculateTotalAmount();
        orderRepository.update(order);
        notifyObservers();
    }

    public void deleteOrder(String id) {
        orderRepository.deleteById(id);
        notifyObservers();
    }

    public void updateOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }
        if (!orderRepository.update(order)) {
            throw new IllegalArgumentException("Order not found");
        }
        notifyObservers();
    }

    public Optional<Order> getOrderById(String id) {
        return orderRepository.findById(id);
    }

    public List<Order> findOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }




}
