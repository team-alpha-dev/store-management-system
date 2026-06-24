package com.storemanagement.view;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProductsView extends JPanel {

    private JComboBox<String> cmbCategoryFilter;
    private JTextField txtSearch;
    private JTable productTable;
    private DefaultTableModel tableModel;
    private JButton btnAdd;
    private JButton btnEdit;
    private JButton btnDelete;
    private JButton btnLowStock;
    private JButton btnRefresh;

    public ProductsView() {
        setLayout(new BorderLayout(10, 10));
        applyComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        initTopPanel();
        initTable();
        initBottomPanel();
    }

    private void initTopPanel() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        topPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        topPanel.add(new JLabel("دسته‌بندی:"));
        cmbCategoryFilter = new JComboBox<>(new String[]{"همه"});
        cmbCategoryFilter.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(cmbCategoryFilter);

        topPanel.add(new JLabel("جستجو:"));
        txtSearch = new JTextField(15);
        txtSearch.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        topPanel.add(txtSearch);

        add(topPanel, BorderLayout.NORTH);
    }

    private void initTable() {
        String[] columns = {"کد کالا", "نام کالا", "قیمت", "موجودی", "دسته‌بندی"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);
        productTable.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        productTable.setRowHeight(30);
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < productTable.getColumnCount(); i++) {
            productTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }


        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        add(scrollPane, BorderLayout.CENTER);
    }

    private void initBottomPanel() {
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnAdd = new JButton("افزودن");
        btnEdit = new JButton("ویرایش");
        btnDelete = new JButton("حذف");
        btnLowStock = new JButton("کمبود موجودی");
        btnRefresh = new JButton("رفرش");

        btnAdd.setBackground(new Color(46, 204, 113));
        btnAdd.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.WHITE);

        bottomPanel.add(btnAdd);
        bottomPanel.add(btnEdit);
        bottomPanel.add(btnDelete);
        bottomPanel.add(btnLowStock);
        bottomPanel.add(btnRefresh);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    public JComboBox<String> getCmbCategoryFilter() { return cmbCategoryFilter; }
    public JTextField getTxtSearch() { return txtSearch; }
    public JTable getProductTable() { return productTable; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JButton getBtnAdd() { return btnAdd; }
    public JButton getBtnEdit() { return btnEdit; }
    public JButton getBtnDelete() { return btnDelete; }
    public JButton getBtnLowStock() { return btnLowStock; }
    public JButton getBtnRefresh() { return btnRefresh; }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
            UIManager.put("defaultFont", new Font("Tahoma", Font.PLAIN, 14));
        } catch (Exception ignored) {}

        JFrame frame = new JFrame("تست پنل کالاها");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.add(new ProductsView());
        frame.setVisible(true);
    }
}
