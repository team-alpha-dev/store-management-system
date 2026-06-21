package com.storemanagement.view;

import javax.swing.*;
import java.awt.*;

public class ProductDialog extends JDialog {

    private JTextField txtCode;
    private JTextField txtName;
    private JTextField txtPrice;
    private JSpinner spnStock;
    private JComboBox<String> cmbCategory;

    private JButton btnOk;
    private JButton btnCancel;

    private boolean confirmed = false;

    public ProductDialog(Frame owner, String title) {
        super(owner, title, true);
        initUI();
    }

    private void initUI() {

        setSize(400, 350);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(5,2,10,10));
        form.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        txtCode = new JTextField();
        txtName = new JTextField();
        txtPrice = new JTextField();
        spnStock = new JSpinner(new SpinnerNumberModel(0,0,100000,1));
        cmbCategory = new JComboBox<>();

        form.add(new JLabel("کد کالا"));
        form.add(txtCode);

        form.add(new JLabel("نام کالا"));
        form.add(txtName);

        form.add(new JLabel("قیمت"));
        form.add(txtPrice);

        form.add(new JLabel("موجودی"));
        form.add(spnStock);

        form.add(new JLabel("دسته بندی"));
        form.add(cmbCategory);

        add(form,BorderLayout.CENTER);

        JPanel buttons = new JPanel();

        btnOk = new JButton("تایید");
        btnCancel = new JButton("انصراف");

        buttons.add(btnOk);
        buttons.add(btnCancel);

        add(buttons,BorderLayout.SOUTH);

        btnOk.addActionListener(e -> {
            confirmed = true;
            dispose();
        });

        btnCancel.addActionListener(e -> {
            confirmed = false;
            dispose();
        });
    }

    public boolean isConfirmed() {
        return confirmed;
    }

    public JTextField getTxtCode() { return txtCode; }
    public JTextField getTxtName() { return txtName; }
    public JTextField getTxtPrice() { return txtPrice; }
    public JSpinner getSpnStock() { return spnStock; }
    public JComboBox<String> getCmbCategory() { return cmbCategory; }
}
