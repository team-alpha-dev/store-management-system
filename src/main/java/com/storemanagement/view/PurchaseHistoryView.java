package com.storemanagement.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PurchaseHistoryView extends JPanel {
    private JTextField searchField;
    private JTextField fromDateField;
    private JTextField toDateField;
    private JButton filterButton;
    private JTable ordersTable;
    private DefaultTableModel tableModel;
    private JButton deleteButton;
    private JButton bulkDeleteButton;
    private JButton refreshButton;
    // این همون دکمه خجالتیه که قایمش کرده بودی!
    private JButton btnExportPdf;

    public PurchaseHistoryView() {
        setupUI();
    }

    private void setupUI() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        topPanel.add(new JLabel("از تاریخ:"));
        fromDateField = new JTextField(8);
        topPanel.add(fromDateField);

        topPanel.add(new JLabel("تا تاریخ:"));
        toDateField = new JTextField(8);
        topPanel.add(toDateField);

        topPanel.add(new JLabel("جستجو:"));
        searchField = new JTextField(12);
        topPanel.add(searchField);

        filterButton = new JButton("اعمال فیلتر");
        topPanel.add(filterButton);

        add(topPanel, BorderLayout.NORTH);


        String[] columns = {"شناسه سفارش", "مشتری", "تاریخ (جلالی)", "مبلغ کل", "وضعیت"};
        tableModel = new DefaultTableModel(columns, 0);
        ordersTable = new JTable(tableModel);
        add(new JScrollPane(ordersTable), BorderLayout.CENTER);


        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        deleteButton = new JButton("حذف تکی");
        bulkDeleteButton = new JButton("حذف همگانی");
        refreshButton = new JButton("بروزرسانی");


        btnExportPdf = new JButton("دریافت فاکتور PDF");

        btnExportPdf.setForeground(new Color(200, 0, 0));


        bottomPanel.add(deleteButton);
        bottomPanel.add(bulkDeleteButton);
        bottomPanel.add(refreshButton);
        bottomPanel.add(btnExportPdf);

        add(bottomPanel, BorderLayout.SOUTH);


        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    }


    public JTextField getSearchField() { return searchField; }
    public JTextField getFromDateField() { return fromDateField; }
    public JTextField getToDateField() { return toDateField; }
    public JButton getFilterButton() { return filterButton; }
    public JTable getOrdersTable() { return ordersTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getBulkDeleteButton() { return bulkDeleteButton; }
    public JButton getRefreshButton() { return refreshButton; }
    // اینم متد گتری که جا مونده بود تا Controller بتونه روش کلیک‌لیسنر بندازه:
    public JButton getBtnExportPdf() { return btnExportPdf; }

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
            System.err.println("ای وای! تم لود نشد: " + ex.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("تست پنل تاریخچه خرید");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            PurchaseHistoryView view = new PurchaseHistoryView();
            frame.add(view);

            frame.applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

            frame.setSize(800, 500);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}

