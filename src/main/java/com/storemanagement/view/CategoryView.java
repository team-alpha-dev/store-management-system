package com.storemanagement.view;

import com.storemanagement.model.Category;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CategoryView extends JPanel {

    public interface CategoryViewListener {
        void onAdd(String name);
        void onEdit(String id, String newName);
        void onDelete(String id);
    }

    private JTextField nameField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JTable table;
    private DefaultTableModel tableModel;
    private CategoryViewListener listener;

    public CategoryView() {
        initUI();
    }

    public void setListener(CategoryViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        inputPanel.add(new JLabel("نام دسته‌بندی:"));
        nameField = new JTextField(20);
        inputPanel.add(nameField);
        addButton = new JButton("افزودن");
        editButton = new JButton("ویرایش");
        deleteButton = new JButton("حذف");
        inputPanel.add(addButton);
        inputPanel.add(editButton);
        inputPanel.add(deleteButton);
        add(inputPanel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"کد", "نام"}, 0) {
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

        addButton.addActionListener(e -> {
            if (listener != null) {
                listener.onAdd(nameField.getText().trim());
            }
        });

        editButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && listener != null) {
                String id = (String) tableModel.getValueAt(row, 0);
                listener.onEdit(id, nameField.getText().trim());
            }
        });

        deleteButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && listener != null) {
                String id = (String) tableModel.getValueAt(row, 0);
                listener.onDelete(id);
            }
        });
    }

    public void updateTable(List<Category> categories) {
        tableModel.setRowCount(0);
        for (Category c : categories) {
            tableModel.addRow(new Object[]{c.getId(), c.getName()});
        }
    }

    public String getEnteredName() {
        return nameField.getText().trim();
    }

    public void clearInput() {
        nameField.setText("");
    }
}
