package com.storemanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReportsView extends JPanel {
    private JLabel totalRevenueLabel;
    private JLabel totalOrdersLabel;
    private JLabel avgOrderValueLabel;

    private JTable topProductsTable;
    private DefaultTableModel productsTableModel;

    private JTable customerSummaryTable;
    private DefaultTableModel customersTableModel;

    private JButton refreshButton;

    public ReportsView() {
        setupUI();
    }

    private void setupUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        JPanel kpiPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        kpiPanel.setBorder(BorderFactory.createTitledBorder("شاخص‌های پایه فروش"));

        totalRevenueLabel = new JLabel("درآمد کل: 0 تومان", SwingConstants.CENTER);
        totalOrdersLabel = new JLabel("تعداد سفارش: 0", SwingConstants.CENTER);
        avgOrderValueLabel = new JLabel("میانگین ارزش سفارش: 0 تومان", SwingConstants.CENTER);


        Font kpiFont = new Font("Tahoma", Font.BOLD, 14);
        totalRevenueLabel.setFont(kpiFont);
        totalOrdersLabel.setFont(kpiFont);
        avgOrderValueLabel.setFont(kpiFont);

        kpiPanel.add(totalRevenueLabel);
        kpiPanel.add(totalOrdersLabel);
        kpiPanel.add(avgOrderValueLabel);

        add(kpiPanel, BorderLayout.NORTH);


        JPanel tablesPanel = new JPanel(new GridLayout(2, 1, 10, 10));


        String[] productCols = {"کد کالا", "نام کالا", "تعداد فروخته شده"};
        productsTableModel = new DefaultTableModel(productCols, 0);
        topProductsTable = new JTable(productsTableModel);
        JPanel topProductsPanel = new JPanel(new BorderLayout());
        topProductsPanel.setBorder(BorderFactory.createTitledBorder("کالاهای پرفروش"));
        topProductsPanel.add(new JScrollPane(topProductsTable), BorderLayout.CENTER);
        tablesPanel.add(topProductsPanel);


        String[] customerCols = {"نام مشتری", "تعداد خرید", "مجموع مبلغ خرید"};
        customersTableModel = new DefaultTableModel(customerCols, 0);
        customerSummaryTable = new JTable(customersTableModel);
        JPanel customerSummaryPanel = new JPanel(new BorderLayout());
        customerSummaryPanel.setBorder(BorderFactory.createTitledBorder("خلاصه خرید مشتریان"));
        customerSummaryPanel.add(new JScrollPane(customerSummaryTable), BorderLayout.CENTER);
        tablesPanel.add(customerSummaryPanel);

        add(tablesPanel, BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        refreshButton = new JButton("بروزرسانی گزارش‌ها");
        bottomPanel.add(refreshButton);
        add(bottomPanel, BorderLayout.SOUTH);


        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    }


    public JLabel getTotalRevenueLabel() { return totalRevenueLabel; }
    public JLabel getTotalOrdersLabel() { return totalOrdersLabel; }
    public JLabel getAvgOrderValueLabel() { return avgOrderValueLabel; }
    public JTable getTopProductsTable() { return topProductsTable; }
    public DefaultTableModel getProductsTableModel() { return productsTableModel; }
    public JTable getCustomerSummaryTable() { return customerSummaryTable; }
    public DefaultTableModel getCustomersTableModel() { return customersTableModel; }
    public JButton getRefreshButton() { return refreshButton; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new com.formdev.flatlaf.FlatLightLaf());
            java.util.Enumeration<Object> keys = UIManager.getDefaults().keys();
            Font font = new Font("Tahoma", Font.PLAIN, 12);
            while (keys.hasMoreElements()) {
                Object key = keys.nextElement();
                Object value = UIManager.get(key);
                if (value instanceof javax.swing.plaf.FontUIResource) {
                    UIManager.put(key, font);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("تست پنل گزارش‌ها");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ReportsView view = new ReportsView();
            frame.add(view);
            frame.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

}
