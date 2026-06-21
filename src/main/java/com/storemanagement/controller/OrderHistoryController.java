package com.storemanagement.controller;

import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;
import com.storemanagement.service.Observer;
import com.storemanagement.service.OrderService;
import com.storemanagement.view.OrderHistoryView;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrderHistoryController implements Observer, OrderHistoryView.OrderHistoryViewListener {

    private final OrderHistoryView view;
    private final OrderService orderService;

    public OrderHistoryController(OrderHistoryView view, OrderService orderService) {
        this.view = view;
        this.orderService = orderService;

        this.view.setListener(this);
        this.orderService.addObserver(this);

        loadOrders();
    }

    private void loadOrders() {
        List<Order> orders = orderService.getAllOrders();
        view.updateOrderTable(orders);
    }

    @Override
    public void onSearchOrders(String customerName, String fromDate, String toDate) {

        List<Order> orders = orderService.getAllOrders();

        // فیلتر تاریخ ساده
        if (fromDate != null && !fromDate.isEmpty()) {
            orders = orders.stream()
                    .filter(o -> o.getOrderDate().compareTo(fromDate) >= 0)
                    .collect(Collectors.toList());
        }

        if (toDate != null && !toDate.isEmpty()) {
            orders = orders.stream()
                    .filter(o -> o.getOrderDate().compareTo(toDate) <= 0)
                    .collect(Collectors.toList());
        }

        view.updateOrderTable(orders);
    }

    @Override
    public void onSelectOrder(String orderId) {

        Optional<Order> optionalOrder = orderService.getOrderById(orderId);

        if (optionalOrder.isEmpty()) {
            view.updateOrderDetails(List.of());
            return;
        }

        Order order = optionalOrder.get();
        List<OrderItem> items = order.getItems();
        view.updateOrderDetails(items);
    }


    @Override
    public void update() {
        loadOrders();
    }
}
