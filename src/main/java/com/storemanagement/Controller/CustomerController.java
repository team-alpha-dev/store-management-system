package com.storemanagement.Controller;

import com.storemanagement.model.Customer;
import com.storemanagement.service.CustomerService;
import com.storemanagement.service.Observer;
import com.storemanagement.view.CustomerDialog;
import com.storemanagement.view.CustomersView;

import javax.swing.*;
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
        view.getBtnRefresh().addActionListener(e -> update());
    }

    private void handleAdd(ActionEvent e) {
        CustomerDialog dialog = new CustomerDialog(null, "ثبت مشتری جدید");
        dialog.getCancelButton().addActionListener(ev -> dialog.dispose());
        dialog.getOkButton().addActionListener(ev -> {
            try {
                String fullName = dialog.getNameField().getText().trim();
                String[] nameParts = fullName.split(" ", 2);
                String firstName = nameParts.length > 0 ? nameParts[0] : "";
                String lastName = nameParts.length > 1 ? nameParts[1] : "";

                String mobile = dialog.getPhoneField().getText().trim();
                String id = "CUST-" + System.currentTimeMillis();

                Customer customer = new Customer(id, firstName, lastName, mobile);
                service.createCustomer(customer);
                dialog.dispose();
                JOptionPane.showMessageDialog(view, "مشتری ثبت شد.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
            }
        });
        dialog.setVisible(true);
    }

    private void handleDelete(ActionEvent e) {
        int selectedRow = view.getCustomerTable().getSelectedRow();
        if (selectedRow >= 0) {
            String id = (String) view.getTableModel().getValueAt(selectedRow, 0);
            service.removeCustomer(id);
        }
    }

    @Override
    public void update() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0);
        for (Customer c : service.getAllCustomers()) {
            model.addRow(new Object[]{
                    c.getId(),
                    c.getFirstName() + " " + c.getLastName(),
                    c.getMobile(),
                    "ثبت نشده"
            });
        }
    }
}