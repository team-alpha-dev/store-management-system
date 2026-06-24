package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CategoriesView extends JPanel {

    private JTable categoryTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnRefresh;

    public CategoriesView() {
        setLayout(new BorderLayout(10, 10));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        initTable();
        initBottomPanel();
    }

    private void initTable() {
        String[] columns = { "نام دسته‌بندی"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        categoryTable = new JTable(tableModel);
        categoryTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        categoryTable.setRowHeight(30);
        categoryTable.setFont(new Font("Tahoma", Font.PLAIN, 14));
        categoryTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 14));

        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(JLabel.RIGHT);
        categoryTable.setDefaultRenderer(Object.class, rightRenderer);

        JScrollPane scrollPane = new JScrollPane(categoryTable);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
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

    public JTable getCategoryTable() { return categoryTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JButton getBtnAdd() { return btnAdd; }
    public JButton getBtnEdit() { return btnEdit; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnRefresh() { return btnRefresh; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        JFrame frame = new JFrame("تست پنل دسته‌بندی‌ها");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.add(new CategoriesView());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}