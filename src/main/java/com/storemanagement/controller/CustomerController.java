package com.storemanagement.controller;

import com.storemanagement.model.Customer;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.Observer;
import com.storemanagement.view.CustomerDialog;
import com.storemanagement.view.CustomersView;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;

public class CustomerController implements Observer {
    private final CustomersView view;
    private final CustomerService service;

    public CustomerController(CustomersView view, CustomerService service) {
        this.view = view;
        this.service = service;
        this.service.addObserver(this);
        initController();
        update();
    }

    private void initController() {
        view.getBtnAdd().addActionListener(this::handleAdd);
        view.getBtnDelete().addActionListener(this::handleDelete);

        view.getBtnEdit().addActionListener(this::handleEdit);

        view.getBtnRefresh().addActionListener(e -> {
            view.getTxtSearchCustomer().setText("");
            update();
        });

        view.getTxtSearchCustomer().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { update(); }

            @Override
            public void removeUpdate(DocumentEvent e) { update(); }

            @Override
            public void changedUpdate(DocumentEvent e) { update(); }
        });
    }

    private void handleAdd(ActionEvent e) {
        CustomerDialog dialog = new CustomerDialog(null, "ثبت مشتری جدید");
        dialog.getCancelButton().addActionListener(ev -> dialog.dispose());
        dialog.getOkButton().addActionListener(ev -> {
            try {
                String firstName = dialog.getFirstName().getText().trim();
                String lastName = dialog.getLastName().getText().trim();
                String mobile = dialog.getPhone().getText().trim();
                String id = "CUST-" + System.currentTimeMillis();

                Customer customer = new Customer(id, firstName, lastName, mobile);
                service.createCustomer(customer);
                dialog.dispose();
                JOptionPane.showMessageDialog(view, "مشتری با موفقیت ثبت شد.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
            }
        });
        dialog.setVisible(true);
    }

    private void handleEdit(ActionEvent e) {
        int selectedRow = view.getCustomerTable().getSelectedRow();

        if (selectedRow >= 0) {
            String id = (String) view.getTableModel().getValueAt(selectedRow, 0);
            String firstName = (String) view.getTableModel().getValueAt(selectedRow, 1);
            String lastName = (String) view.getTableModel().getValueAt(selectedRow, 2);
            String mobile = (String) view.getTableModel().getValueAt(selectedRow, 3);

            CustomerDialog dialog = new CustomerDialog(null, "ویرایش اطلاعات مشتری");
            dialog.setFirstName(firstName);
            dialog.setLastName(lastName);
            dialog.setPhone(mobile);

            dialog.getCancelButton().addActionListener(ev -> dialog.dispose());
            dialog.getOkButton().addActionListener(ev -> {
                try {
                    String newFirstName = dialog.getFirstName().getText().trim();
                    String newLastName = dialog.getLastName().getText().trim();
                    String newMobile = dialog.getPhone().getText().trim();

                    // ساخت شیء مشتری با همان شناسه قبلی اما اطلاعات جدید
                    Customer updatedCustomer = new Customer(id, newFirstName, newLastName, newMobile);

                    // 💡 نکته: فرض شده نام متد ویرایش در سرویس شما updateCustomer است. اگر متفاوت است تغییرش بده.
                    service.updateCustomer(updatedCustomer);

                    dialog.dispose();
                    JOptionPane.showMessageDialog(view, "اطلاعات مشتری با موفقیت بروزرسانی شد.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
                }
            });
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک مشتری را از جدول انتخاب کنید.");
        }
    }

    private void handleDelete(ActionEvent e) {
        int selectedRow = view.getCustomerTable().getSelectedRow();
        if (selectedRow >= 0) {
            String id = (String) view.getTableModel().getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(view, "آیا از حذف مشتری مطمئن هستید؟", "تایید حذف", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    service.removeCustomer(id);
                    JOptionPane.showMessageDialog(view, "مشتری با موفقیت حذف شد.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "خطا در حذف: " + ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(view, "لطفاً ابتدا یک مشتری را از جدول انتخاب کنید.");
        }
    }

    @Override
    public void update() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);

        String query = view.getSearchCustomerText().trim().toLowerCase();

        for (Customer c : service.getAllCustomers()) {
            boolean matches = query.isEmpty() ||
                    (c.getFirstName() != null && c.getFirstName().toLowerCase().contains(query)) ||
                    (c.getLastName() != null && c.getLastName().toLowerCase().contains(query)) ||
                    (c.getMobile() != null && c.getMobile().contains(query)) ||
                    (c.getId() != null && c.getId().toLowerCase().contains(query));

            if (matches) {
                model.addRow(new Object[]{
                        c.getId(),
                        c.getFirstName(),
                        c.getLastName(),
                        c.getMobile()
                });
            }
        }
    }
}