package com.storemanagement.view;

import com.storemanagement.model.Order;
import com.storemanagement.model.OrderItem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class OrderHistoryView extends JPanel {

    public interface OrderHistoryViewListener {
        void onSearchOrders(String customerName, String fromDate, String toDate);
        void onSelectOrder(String orderId);
    }

    private JTextField customerSearchField;
    private JTextField fromDateField;
    private JTextField toDateField;
    private JButton searchButton;
    private JTable orderTable;
    private JTable detailTable;
    private DefaultTableModel orderTableModel;
    private DefaultTableModel detailTableModel;
    private OrderHistoryViewListener listener;

    public OrderHistoryView() {
        initUI();
    }

    public void setListener(OrderHistoryViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        filterPanel.add(new JLabel("نام مشتری:"));
        customerSearchField = new JTextField(12);
        filterPanel.add(customerSearchField);
        filterPanel.add(new JLabel("از تاریخ:"));
        fromDateField = new JTextField(10);
        filterPanel.add(fromDateField);
        filterPanel.add(new JLabel("تا تاریخ:"));
        toDateField = new JTextField(10);
        filterPanel.add(toDateField);
        searchButton = new JButton("جستجو");
        filterPanel.add(searchButton);
        add(filterPanel, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        orderTableModel = new DefaultTableModel(new Object[]{"شماره", "تاریخ", "مشتری", "مبلغ کل"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        orderTable = new JTable(orderTableModel);
        orderTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane orderScroll = new JScrollPane(orderTable);
        splitPane.setTopComponent(orderScroll);

        detailTableModel = new DefaultTableModel(new Object[]{"کالا", "تعداد", "قیمت واحد", "قیمت کل"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        detailTable = new JTable(detailTableModel);
        detailTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane detailScroll = new JScrollPane(detailTable);

        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        detailPanel.add(new JLabel("جزئیات سفارش"), BorderLayout.NORTH);
        detailPanel.add(detailScroll, BorderLayout.CENTER);
        splitPane.setBottomComponent(detailPanel);
        splitPane.setDividerLocation(300);

        add(splitPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> {
            if (listener != null) {
                listener.onSearchOrders(
                        customerSearchField.getText().trim(),
                        fromDateField.getText().trim(),
                        toDateField.getText().trim()
                );
            }
        });

        orderTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = orderTable.getSelectedRow();
                if (row >= 0 && listener != null) {
                    String orderId = (String) orderTableModel.getValueAt(row, 0);
                    listener.onSelectOrder(orderId);
                }
            }
        });
    }

    public void updateOrderTable(List<Order> orders) {
        orderTableModel.setRowCount(0);
        for (Order o : orders) {
            orderTableModel.addRow(new Object[]{
                    o.getId(),
                    o.getOrderDate(),
                    o.getCustomerId(),
                    o.getTotalAmount()
            });
        }
    }

    public void updateOrderDetails(List<OrderItem> items) {
        detailTableModel.setRowCount(0);
        for (OrderItem item : items) {
            detailTableModel.addRow(new Object[]{
                    item.getProductName(),
                    item.getQuantity(),
                    item.getUnitPrice(),
                    item.getTotalPrice()
            });
        }
    }

    public void clearDetails() {
        detailTableModel.setRowCount(0);
    }
}
