package com.storemanagement.controller;

import com.storemanagement.model.Customer;
import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;
import com.storemanagement.model.Product;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.Observer;
import com.storemanagement.service.OrderService;
import com.storemanagement.service.ProductService;
import com.storemanagement.util.CsvUtil;
import com.storemanagement.util.PdfUtil;
import com.storemanagement.view.ReportsView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.ComponentOrientation;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReportController implements Observer {

    private static final Logger LOGGER = Logger.getLogger(ReportController.class.getName());

    private final ReportsView view;
    private final OrderService orderService;
    private final ProductService productService;
    private final CustomerService customerService;

    public ReportController(ReportsView view, OrderService orderService, ProductService productService, CustomerService customerService) {
        this.view = view;
        this.orderService = orderService;
        this.productService = productService;
        this.customerService = customerService;

        this.orderService.addObserver(this);
        this.productService.addObserver(this);
        this.customerService.addObserver(this);

        initController();
        update();
    }

    private void initController() {
        if (view.getRefreshButton() != null) {
            view.getRefreshButton().addActionListener(e -> {
                calculateAndRefreshReport();
                JOptionPane.showMessageDialog(view, "گزارش‌ها با موفقیت به روزرسانی شدند.", "بروزرسانی", JOptionPane.INFORMATION_MESSAGE);
            });
        }

        if (view.getBtnExportProducts() != null) {
            view.getBtnExportProducts().addActionListener(this::showProductsExportMenu);
        }

        if (view.getBtnExportCustomers() != null) {
            view.getBtnExportCustomers().addActionListener(this::showCustomersExportMenu);
        }
    }

    private void showProductsExportMenu(ActionEvent e) {
        DefaultTableModel model = view.getProductsTableModel();
        if (validateEmptyTable(model)) return;

        JPopupMenu exportMenu = new JPopupMenu();
        exportMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JMenuItem pdfItem = new JMenuItem("خروجی PDF چاپی");
        pdfItem.addActionListener(ae -> PdfUtil.exportTableToPdf("گزارش کالاهای پرفروش", model));

        JMenuItem excelItem = new JMenuItem("خروجی اکسل (CSV)");
        excelItem.addActionListener(ae -> CsvUtil.exportTableToCsv("گزارش_کالاهای_پرفروش", model, view));

        exportMenu.add(pdfItem);
        exportMenu.add(excelItem);

        JButton sourceButton = (JButton) e.getSource();
        exportMenu.show(sourceButton, 0, sourceButton.getHeight());
    }

    private void showCustomersExportMenu(ActionEvent e) {
        DefaultTableModel model = view.getCustomersTableModel();
        if (validateEmptyTable(model)) return;

        JPopupMenu exportMenu = new JPopupMenu();
        exportMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JMenuItem pdfItem = new JMenuItem("خروجی PDF چاپی");
        pdfItem.addActionListener(ae -> PdfUtil.exportTableToPdf("گزارش مشتریان برتر", model));

        JMenuItem excelItem = new JMenuItem("خروجی اکسل (CSV)");
        excelItem.addActionListener(ae -> CsvUtil.exportTableToCsv("گزارش_مشتریان_برتر", model, view));

        exportMenu.add(pdfItem);
        exportMenu.add(excelItem);

        JButton sourceButton = (JButton) e.getSource();
        exportMenu.show(sourceButton, 0, sourceButton.getHeight());
    }

    private boolean validateEmptyTable(DefaultTableModel model) {
        if (model == null || model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(view, "داده‌ای در جدول برای خروجی گرفتن وجود ندارد.", "گزارش خالی", JOptionPane.WARNING_MESSAGE);
            return true;
        }
        return false;
    }

    @Override
    public void update() {
        SwingUtilities.invokeLater(() -> {
            try {
                calculateAndRefreshReport();
            } catch (Exception ex) {
                LOGGER.log(Level.SEVERE, "خطا در به روزرسانی خودکار تب گزارشات", ex);
            }
        });
    }

    private void calculateAndRefreshReport() {
        List<Order> orders = orderService.getAllOrders();

        long totalRevenue = 0;
        int totalOrders = orders.size();
        long avgOrderValue = 0;

        Map<String, Integer> productQuantities = new HashMap<>();
        Map<String, String> productNames = new HashMap<>();

        Map<String, Integer> customerOrderCounts = new HashMap<>();
        Map<String, Long> customerTotalSpent = new HashMap<>();
        Map<String, String> customerNames = new HashMap<>();

        productService.getAllProducts().forEach(product -> {
            productNames.put(product.getCode(), product.getName());
            productQuantities.put(product.getCode(), 0);
        });

        customerService.getAllCustomers().forEach(customer -> {
            String fullName = customer.getFirstName() + " " + customer.getLastName();
            customerNames.put(customer.getId(), fullName);
            customerOrderCounts.put(customer.getId(), 0);
            customerTotalSpent.put(customer.getId(), 0L);
        });

        for (Order order : orders) {
            totalRevenue += order.getTotalAmount();

            String customerId = order.getCustomerId();
            if (customerId != null && customerTotalSpent.containsKey(customerId)) {
                customerOrderCounts.put(customerId, customerOrderCounts.get(customerId) + 1);
                customerTotalSpent.put(customerId, customerTotalSpent.get(customerId) + order.getTotalAmount());
            }

            if (order.getItems() != null) {
                for (OrderItem item : order.getItems()) {
                    String productCode = item.getProductId();
                    if (productCode != null && productQuantities.containsKey(productCode)) {
                        productQuantities.put(productCode, productQuantities.get(productCode) + item.getQuantity());
                    }
                }
            }
        }

        if (totalOrders > 0) {
            avgOrderValue = totalRevenue / totalOrders;
        }

        view.updateKPILabels(totalRevenue, totalOrders, avgOrderValue);
        updateTopProductsTable(productNames, productQuantities);
        updateCustomerSummaryTable(customerNames, customerOrderCounts, customerTotalSpent);
    }

    private void updateTopProductsTable(Map<String, String> names, Map<String, Integer> quantities) {
        DefaultTableModel model = view.getProductsTableModel();
        model.setRowCount(0);

        List<Map.Entry<String, Integer>> sortedProducts = new ArrayList<>(quantities.entrySet());
        sortedProducts.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for (Map.Entry<String, Integer> entry : sortedProducts) {
            String productCode = entry.getKey();
            String productName = names.getOrDefault(productCode, "کالای نامشخص (" + productCode + ")");
            model.addRow(new Object[]{productCode, productName, entry.getValue()});
        }
    }

    private void updateCustomerSummaryTable(Map<String, String> names, Map<String, Integer> counts, Map<String, Long> spent) {
        DefaultTableModel model = view.getCustomersTableModel();
        model.setRowCount(0);

        List<Map.Entry<String, Long>> sortedCustomers = new ArrayList<>(spent.entrySet());
        sortedCustomers.sort((a, b) -> b.getValue().compareTo(a.getValue()));

        for (Map.Entry<String, Long> entry : sortedCustomers) {
            String customerId = entry.getKey();
            String fullName = names.getOrDefault(customerId, "مشتری نامشخص (" + customerId + ")");
            int orderCount = counts.getOrDefault(customerId, 0);
            long totalSpent = entry.getValue();

            model.addRow(new Object[]{
                    fullName,
                    orderCount,
                    String.format("%,d", totalSpent) + " تومان"
            });
        }
    }
}