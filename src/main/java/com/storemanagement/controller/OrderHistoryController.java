package com.storemanagement.controller;

import com.storemanagement.model.Customer;
import com.storemanagement.model.Order;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.Observer;
import com.storemanagement.service.OrderService;
import com.storemanagement.util.PdfUtil;
import com.storemanagement.util.DateUtils;
import com.storemanagement.view.OrderHistoryView;

import javax.swing.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrderHistoryController implements Observer, OrderHistoryView.OrderHistoryViewListener {

    private final OrderHistoryView view;
    private final OrderService orderService;
    private final CustomerService customerService;
    private String selectedOrderId = null;

    public OrderHistoryController(OrderHistoryView view, OrderService orderService, CustomerService customerService) {
        this.view = view;
        this.orderService = orderService;
        this.customerService = customerService;

        this.view.setListener(this);
        this.orderService.addObserver(this);
        this.customerService.addObserver(this);

        loadOrders();
    }

    private void loadOrders() {
        List<Order> orders = orderService.getAllOrders();
        List<Customer> customers = customerService.getAllCustomers();
        view.updateOrderTable(orders, customers);
    }

    @Override
    public void update() {
        loadOrders();
    }

    @Override
    public void onSearchOrders(String customerName, String fromDate, String toDate, String freeSearch) {
        List<Order> allOrders = orderService.getAllOrders();
        List<Customer> allCustomers = customerService.getAllCustomers();

        List<Order> filteredOrders = allOrders.stream().filter(order -> {

            if (!customerName.isEmpty()) {
                String cName = allCustomers.stream()
                        .filter(c -> c.getId().equals(order.getCustomerId()))
                        .map(c -> (c.getFirstName() + " " + c.getLastName()).toLowerCase())
                        .findFirst()
                        .orElse("");
                if (!cName.contains(customerName.toLowerCase())) {
                    return false;
                }
            }

            if (order.getOrderDate() != null && !order.getOrderDate().isBlank()) {
                String orderDateTime = order.getOrderDate();

                // 🟢 پردازش هوشمند بازه زمانی شروع (From Date)
                String startBound;
                if (fromDate.isEmpty()) {
                    startBound = "0000/00/00 00:00:00";
                } else if (fromDate.contains(" ")) {
                    // اگر فرمت تاریخ جدید همراه ساعت باشد (مانند: 1405/04/01 12:30) ثانیه را اضافه میکند
                    startBound = fromDate + ":00";
                } else {
                    startBound = fromDate + " 00:00:00";
                }

                // 🟢 پردازش هوشمند بازه زمانی پایان (To Date)
                String endBound;
                if (toDate.isEmpty()) {
                    endBound = "9999/12/30 23:59:59";
                } else if (toDate.contains(" ")) {
                    // ثانیه پایانی را اضافه میکند تا فاکتورهای دقیقاً آن دقیقه هم فیلتر شوند
                    endBound = toDate + ":59";
                } else {
                    endBound = toDate + " 23:59:59";
                }

                if (!DateUtils.isDateRange(orderDateTime, startBound, endBound)) {
                    return false;
                }
            } else if (!fromDate.isEmpty() || !toDate.isEmpty()) {
                return false;
            }

            if (!freeSearch.isEmpty()) {
                String searchLower = freeSearch.toLowerCase();
                boolean matchId = order.getId().toLowerCase().contains(searchLower);
                boolean matchItems = order.getItems() != null && order.getItems().stream()
                        .anyMatch(item -> item.getProductName().toLowerCase().contains(searchLower)
                                || item.getProductId().toLowerCase().contains(searchLower));

                if (!matchId && !matchItems) {
                    return false;
                }
            }

            return true;
        }).collect(Collectors.toList());

        view.updateOrderTable(filteredOrders, allCustomers);
        selectedOrderId = null;
    }

    @Override
    public void onSelectOrder(String orderId) {
        this.selectedOrderId = orderId;
    }

    @Override
    public void onDeleteSelectedOrder(String orderId) {
        int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف فاکتور مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            orderService.deleteOrder(orderId);
            selectedOrderId = null;
        }
    }

    @Override
    public void onDeleteAllOrders() {
        if (orderService.getAllOrders().isEmpty()) return;
        int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف کل فاکتورها مطمئن هستید؟", "حذف کلی", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            for (Order o : orderService.getAllOrders()) {
                orderService.deleteOrder(o.getId());
            }
            selectedOrderId = null;
        }
    }

    @Override
    public void onRefreshOrders() {
        loadOrders();
        selectedOrderId = null;
    }

    @Override
    public void onExportPdf() {
        if (selectedOrderId == null) {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک فاکتور را از جدول انتخاب کنید.", "توجه", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Optional<Order> optionalOrder = orderService.getOrderById(selectedOrderId);
        if (optionalOrder.isPresent()) {
            Order order = optionalOrder.get();
            Customer customer = customerService.getAllCustomers().stream()
                    .filter(c -> c.getId().equals(order.getCustomerId()))
                    .findFirst()
                    .orElse(null);
            PdfUtil.exportOrderToPdf(order);
        }
    }
}