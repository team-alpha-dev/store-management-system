package com.storemanagement.view;

import com.storemanagement.model.Category;
import com.storemanagement.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductView extends JPanel {

    public interface ProductViewListener {
        void onAdd(String name, long price, int stock, String categoryId);
        void onEdit(String code, String name, long price, int stock, String categoryId);
        void onDelete(String code);
        void onSearch(String query);
    }

    private JTextField searchField;
    private JTextField nameField;
    private JTextField priceField;
    private JTextField stockField;
    private JComboBox<String> categoryCombo;
    private List<Category> categoryList;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JTable table;
    private DefaultTableModel tableModel;
    private ProductViewListener listener;

    public ProductView() {
        initUI();
    }

    public void setListener(ProductViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("جستجو (نام یا کد):"));
        searchField = new JTextField(15);
        searchPanel.add(searchField);
        searchButton = new JButton("جستجو");
        searchPanel.add(searchButton);
        add(searchPanel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.EAST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        inputPanel.add(new JLabel("نام کالا:"), gbc);
        gbc.gridx = 1;
        nameField = new JTextField(15);
        inputPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        inputPanel.add(new JLabel("قیمت (ریال):"), gbc);
        gbc.gridx = 1;
        priceField = new JTextField(15);
        inputPanel.add(priceField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        inputPanel.add(new JLabel("موجودی:"), gbc);
        gbc.gridx = 1;
        stockField = new JTextField(15);
        inputPanel.add(stockField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        inputPanel.add(new JLabel("دسته‌بندی:"), gbc);
        gbc.gridx = 1;
        categoryCombo = new JComboBox<>();
        inputPanel.add(categoryCombo, gbc);

        add(inputPanel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addButton = new JButton("افزودن");
        editButton = new JButton("ویرایش");
        deleteButton = new JButton("حذف");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(new Object[]{"کد", "نام", "دسته", "قیمت", "موجودی"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> {
            if (listener != null) {
                listener.onSearch(searchField.getText().trim());
            }
        });

        addButton.addActionListener(e -> {
            if (listener != null) {
                String name = nameField.getText().trim();
                long price = Long.parseLong(priceField.getText().trim());
                int stock = Integer.parseInt(stockField.getText().trim());
                String catId = getSelectedCategoryId();
                listener.onAdd(name, price, stock, catId);
            }
        });

        editButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && listener != null) {
                String code = (String) tableModel.getValueAt(row, 0);
                String name = nameField.getText().trim();
                long price = Long.parseLong(priceField.getText().trim());
                int stock = Integer.parseInt(stockField.getText().trim());
                String catId = getSelectedCategoryId();
                listener.onEdit(code, name, price, stock, catId);
            }
        });

        deleteButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && listener != null) {
                String code = (String) tableModel.getValueAt(row, 0);
                listener.onDelete(code);
            }
        });
    }

    private String getSelectedCategoryId() {
        int idx = categoryCombo.getSelectedIndex();
        if (idx >= 0 && categoryList != null && idx < categoryList.size()) {
            return categoryList.get(idx).getId();
        }
        return null;
    }

    public void updateProductTable(List<Product> products) {
        tableModel.setRowCount(0);
        for (Product p : products) {
            tableModel.addRow(new Object[]{
                    p.getCode(),
                    p.getName(),
                    p.getCategoryId(),
                    p.getPrice(),
                    p.getStock()
            });
        }
    }

    public void setCategoryList(List<Category> categories) {
        this.categoryList = categories;
        categoryCombo.removeAllItems();
        for (Category c : categories) {
            categoryCombo.addItem(c.getName());
        }
    }

    public void fillInputFromSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            nameField.setText((String) tableModel.getValueAt(row, 1));
            priceField.setText(String.valueOf(tableModel.getValueAt(row, 3)));
            stockField.setText(String.valueOf(tableModel.getValueAt(row, 4)));
            String catId = (String) tableModel.getValueAt(row, 2);
            if (categoryList != null) {
                for (int i = 0; i < categoryList.size(); i++) {
                    if (categoryList.get(i).getId().equals(catId)) {
                        categoryCombo.setSelectedIndex(i);
                        break;
                    }
                }
            }
        }
    }
}

