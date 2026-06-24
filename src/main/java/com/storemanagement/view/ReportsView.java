package com.storemanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportsView extends JPanel {

    private JLabel totalRevenueLabel;
    private JLabel totalOrdersLabel;
    private JLabel avgOrderValueLabel;
    private JTable topProductsTable;
    private JTable customerSummaryTable;
    private DefaultTableModel productsTableModel;
    private DefaultTableModel customersTableModel;
    private JButton refreshButton;

    private JButton btnExportProducts;
    private JButton btnExportCustomers;

    public ReportsView() {
        setLayout(new BorderLayout(10, 10));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        initComponents();
        layoutComponents();
    }

    private void initComponents() {
        totalRevenueLabel = new JLabel("0");
        totalOrdersLabel = new JLabel("0");
        avgOrderValueLabel = new JLabel("0");

        String[] productCols = {"کد کالا", "نام کالا", "تعداد فروخته شده"};
        productsTableModel = new DefaultTableModel(productCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        topProductsTable = new JTable(productsTableModel);
        setupTableAlignment(topProductsTable);

        String[] customerCols = {"نام مشتری", "تعداد خرید", "مجموع مبلغ خرید"};
        customersTableModel = new DefaultTableModel(customerCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        customerSummaryTable = new JTable(customersTableModel);
        setupTableAlignment(customerSummaryTable);

        refreshButton = new JButton("به‌روزرسانی گزارش‌ها");

        btnExportProducts = new JButton("خروجی گزارش کالاهای پرفروش");
        btnExportCustomers = new JButton("خروجی گزارش وضعیت مشتریان");
    }

    private void setupTableAlignment(JTable table) {
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        table.setRowHeight(30);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        table.setDefaultRenderer(Object.class, centerRenderer);
        if (table.getTableHeader() != null) {
            table.getTableHeader().setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        }
    }

    private void layoutComponents() {
        JPanel kpiPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        kpiPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        kpiPanel.add(createKPICard("درآمد کل", totalRevenueLabel));
        kpiPanel.add(createKPICard("تعداد کل سفارشات", totalOrdersLabel));
        kpiPanel.add(createKPICard("میانگین ارزش سفارش", avgOrderValueLabel));
        add(kpiPanel, BorderLayout.NORTH);

        JPanel tablesPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        tablesPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel prodSection = new JPanel(new BorderLayout(5, 5));
        prodSection.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        prodSection.setBorder(BorderFactory.createTitledBorder("کالاهای پرفروش"));
        prodSection.add(new JScrollPane(topProductsTable), BorderLayout.CENTER);

        JPanel prodBtnPane = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        prodBtnPane.add(btnExportProducts);
        prodSection.add(prodBtnPane, BorderLayout.SOUTH);
        tablesPanel.add(prodSection);

        JPanel custSection = new JPanel(new BorderLayout(5, 5));
        custSection.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        custSection.setBorder(BorderFactory.createTitledBorder("وضعیت و خلاصه خرید مشتریان"));
        custSection.add(new JScrollPane(customerSummaryTable), BorderLayout.CENTER);

        JPanel custBtnPane = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        custBtnPane.add(btnExportCustomers);
        custSection.add(custBtnPane, BorderLayout.SOUTH);
        tablesPanel.add(custSection);

        add(tablesPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(refreshButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createKPICard(String title, JLabel valueLabel) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(BorderFactory.createEtchedBorder());

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Tahoma", Font.PLAIN, 12));

        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        valueLabel.setFont(new Font("Tahoma", Font.BOLD, 16));

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(valueLabel, BorderLayout.CENTER);

        return panel;
    }

    public void updateKPILabels(long totalRevenue, int totalOrders, long avgOrderValue) {
        totalRevenueLabel.setText(String.format("%,d تومان", totalRevenue));
        totalOrdersLabel.setText(String.valueOf(totalOrders));
        avgOrderValueLabel.setText(String.format("%,d تومان", avgOrderValue));
    }

    public DefaultTableModel getProductsTableModel() { return productsTableModel; }
    public DefaultTableModel getCustomersTableModel() { return customersTableModel; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getBtnExportProducts() { return btnExportProducts; }
    public JButton getBtnExportCustomers() { return btnExportCustomers; }
}