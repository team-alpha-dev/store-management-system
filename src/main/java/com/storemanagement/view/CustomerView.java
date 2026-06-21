package com.storemanagement.view;

import com.storemanagement.model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CustomerView extends JPanel {

    public interface CustomerViewListener {
        void onAdd(String firstName, String lastName, String mobile);
        void onEdit(String id, String firstName, String lastName, String mobile);
        void onDelete(String id);
        void onSearch(String query);
    }

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField mobileField;
    private JTextField searchField;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JTable table;
    private DefaultTableModel tableModel;
    private CustomerViewListener listener;

    public CustomerView() {
        initUI();
    }

    public void setListener(CustomerViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        searchPanel.add(new JLabel("جستجو (نام/موبایل):"));
        searchField = new JTextField(15);
        searchPanel.add(searchField);
        searchButton = new JButton("جستجو");
        searchPanel.add(searchButton);
        add(searchPanel, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        inputPanel.add(new JLabel("نام:"));
        firstNameField = new JTextField(10);
        inputPanel.add(firstNameField);
        inputPanel.add(new JLabel("نام خانوادگی:"));
        lastNameField = new JTextField(10);
        inputPanel.add(lastNameField);
        inputPanel.add(new JLabel("موبایل:"));
        mobileField = new JTextField(12);
        inputPanel.add(mobileField);
        add(inputPanel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        addButton = new JButton("افزودن");
        editButton = new JButton("ویرایش");
        deleteButton = new JButton("حذف");
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        add(buttonPanel, BorderLayout.SOUTH);

        tableModel = new DefaultTableModel(new Object[]{"کد", "نام", "نام خانوادگی", "موبایل"}, 0) {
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
                listener.onAdd(
                        firstNameField.getText().trim(),
                        lastNameField.getText().trim(),
                        mobileField.getText().trim()
                );
            }
        });

        editButton.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0 && listener != null) {
                String id = (String) tableModel.getValueAt(row, 0);
                listener.onEdit(
                        id,
                        firstNameField.getText().trim(),
                        lastNameField.getText().trim(),
                        mobileField.getText().trim()
                );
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

    public void updateCustomerTable(List<Customer> customers) {
        tableModel.setRowCount(0);
        for (Customer c : customers) {
            tableModel.addRow(new Object[]{
                    c.getId(),
                    c.getFirstName(),
                    c.getLastName(),
                    c.getMobile()
            });
        }
    }

    public void fillInputFromSelectedRow() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            firstNameField.setText((String) tableModel.getValueAt(row, 1));
            lastNameField.setText((String) tableModel.getValueAt(row, 2));
            mobileField.setText((String) tableModel.getValueAt(row, 3));
        }
    }

    public void clearInputs() {
        firstNameField.setText("");
        lastNameField.setText("");
        mobileField.setText("");
    }
}
