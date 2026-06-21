package com.storemanagement.controller;

import com.storemanagement.model.Customer;
import com.storemanagement.service.CustomerService;
import com.storemanagement.view.CustomerDialog;
import com.storemanagement.view.CustomersView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.UUID;

public class CustomerController {

    private final CustomersView view;
    private final CustomerService customerService;

    public CustomerController(CustomersView view, CustomerService customerService) {
        this.view = view;
        this.customerService = customerService;

        initController();
        loadCustomers();
    }

    private void initController() {
        view.getBtnAdd().addActionListener(e -> addCustomer());
        view.getBtnEdit().addActionListener(e -> editCustomer());
        view.getBtnDelete().addActionListener(e -> deleteCustomer());
        view.getBtnRefresh().addActionListener(e -> loadCustomers());
    }

    private void loadCustomers() {
        try {
            List<Customer> customers = customerService.getAllCustomers();

            DefaultTableModel model = view.getTableModel();
            model.setRowCount(0);

            for (Customer c : customers) {
                model.addRow(new Object[]{
                        c.getId(),
                        c.getFirstName(),
                        c.getLastName(),
                        c.getMobile()
                });
            }

        } catch (Exception ex) {
            showError("خطا در بارگذاری مشتریان: " + ex.getMessage());
        }
    }

    private void addCustomer() {
        CustomerDialog dialog = new CustomerDialog(getParentFrame(), "افزودن مشتری");
        dialog.setVisible(true);

        if (!dialog.isConfirmed()) {
            return;
        }

        String firstName = dialog.getFirstName();
        String lastName = dialog.getLastName();
        String mobile = dialog.getPhone();

        if (!validateInput(firstName, lastName, mobile)) {
            return;
        }

        Customer customer = new Customer(
                generateCustomerId(),
                firstName,
                lastName,
                mobile
        );

        try {
            customerService.createCustomer(customer);
            loadCustomers();
            showMessage("مشتری با موفقیت اضافه شد.");
        } catch (Exception ex) {
            showError("خطا در افزودن مشتری: " + ex.getMessage());
        }
    }

    private void editCustomer() {
        int row = view.getCustomerTable().getSelectedRow();

        if (row == -1) {
            showMessage("لطفاً یک مشتری را انتخاب کنید.");
            return;
        }

        DefaultTableModel model = view.getTableModel();

        String id = model.getValueAt(row, 0).toString();
        String firstName = model.getValueAt(row, 1).toString();
        String lastName = model.getValueAt(row, 2).toString();
        String mobile = model.getValueAt(row, 3).toString();

        CustomerDialog dialog = new CustomerDialog(getParentFrame(), "ویرایش مشتری");

        dialog.setFirstName(firstName);
        dialog.setLastName(lastName);
        dialog.setPhone(mobile);

        dialog.setVisible(true);

        if (!dialog.isConfirmed()) {
            return;
        }

        String newFirstName = dialog.getFirstName();
        String newLastName = dialog.getLastName();
        String newMobile = dialog.getPhone();

        if (!validateInput(newFirstName, newLastName, newMobile)) {
            return;
        }

        Customer updatedCustomer = new Customer(
                id,
                newFirstName,
                newLastName,
                newMobile
        );

        try {
            customerService.updateCustomer(updatedCustomer);
            loadCustomers();
            showMessage("مشتری با موفقیت ویرایش شد.");
        } catch (Exception ex) {
            showError("خطا در ویرایش مشتری: " + ex.getMessage());
        }
    }

    private void deleteCustomer() {
        int row = view.getCustomerTable().getSelectedRow();

        if (row == -1) {
            showMessage("لطفاً یک مشتری را انتخاب کنید.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                view,
                "آیا از حذف این مشتری مطمئن هستید؟",
                "تأیید حذف",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String id = view.getTableModel().getValueAt(row, 0).toString();

        try {
            customerService.removeCustomer(id);
            loadCustomers();
            showMessage("مشتری با موفقیت حذف شد.");
        } catch (Exception ex) {
            showError("خطا در حذف مشتری: " + ex.getMessage());
        }
    }

    private boolean validateInput(String firstName, String lastName, String mobile) {
        if (firstName == null || firstName.isBlank()) {
            showMessage("نام مشتری را وارد کنید.");
            return false;
        }

        if (lastName == null || lastName.isBlank()) {
            showMessage("نام خانوادگی مشتری را وارد کنید.");
            return false;
        }

        if (mobile == null || mobile.isBlank()) {
            showMessage("شماره موبایل مشتری را وارد کنید.");
            return false;
        }

        return true;
    }

    private String generateCustomerId() {
        return "C-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private Frame getParentFrame() {
        Window window = SwingUtilities.getWindowAncestor(view);

        if (window instanceof Frame) {
            return (Frame) window;
        }

        return null;
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(view, message);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(
                view,
                message,
                "خطا",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
