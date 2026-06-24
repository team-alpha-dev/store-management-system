package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CustomersView extends JPanel {

    private JTable customerTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;
    private JTextField searchCustomerText;

    public CustomersView() {
        setLayout(new BorderLayout(10, 10));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        TopPanel();
        initTable();
        initBottomPanel();
    }

    private void TopPanel(){
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        topPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        searchCustomerText = new JTextField(15);
        searchCustomerText.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JLabel searchCustomerLabel = new JLabel("جستجوی مشتری: ");

        topPanel.add(searchCustomerLabel);
        topPanel.add(searchCustomerText);
        add(topPanel, BorderLayout.NORTH);
    }

    private void initTable() {
        String[] columns = {
                "شناسه مشتری",
                "نام",
                "نام خانوادگی",
                "شماره موبایل"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        customerTable.setRowHeight(30);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < customerTable.getColumnCount(); i++) {
            customerTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(customerTable);
        scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnAdd = new JButton("افزودن");
        btnEdit = new JButton("ویرایش");
        btnDelete = new JButton("حذف");
        btnRefresh = new JButton("رفرش");

        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);

        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);

        bottomPanel.add(btnAdd);
        bottomPanel.add(btnEdit);
        bottomPanel.add(btnDelete);
        bottomPanel.add(btnRefresh);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public JTable getCustomerTable() {
        return customerTable;
    }

    public DefaultTableModel getTableModel() {
        return tableModel;
    }

    public JButton getBtnAdd() {
        return btnAdd;
    }

    public JButton getBtnEdit() {
        return btnEdit;
    }

    public JButton getBtnDelete() {
        return btnDelete;
    }

    public JButton getBtnRefresh() {
        return btnRefresh;
    }

    public String getSearchCustomerText() {
        return searchCustomerText.getText();
    }

    public JTextField getTxtSearchCustomer() {
        return searchCustomerText;
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        JFrame frame = new JFrame("تست پنل مشتریان");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);

        frame.add(new CustomersView());
        frame.setVisible(true);
    }
}