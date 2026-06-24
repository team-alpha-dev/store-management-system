package com.storemanagement.view;

import com.storemanagement.model.Order;
import com.storemanagement.model.Customer;
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class OrderHistoryView extends JPanel {

    public interface OrderHistoryViewListener {
        void onSearchOrders(String customerName, String fromDate, String toDate, String freeSearch);
        void onSelectOrder(String orderId);
        void onDeleteSelectedOrder(String orderId);
        void onDeleteAllOrders();
        void onRefreshOrders();
        void onExportPdf();
    }

    private JTextField customerSearchField;
    private JTextField fromDateField;
    private JTextField toDateField;
    private JTextField freeSearchField;

    private JButton btnSelectFromDate;
    private JButton btnSelectToDate;
    private JButton searchButton;

    private JTable orderTable;
    private DefaultTableModel orderTableModel;
    private OrderHistoryViewListener listener;

    private JButton btnDeleteSelected;
    private JButton btnDeleteAll;
    private JButton btnRefresh;
    private JButton btnExportPdf;

    public OrderHistoryView() {
        initUI();
    }

    public void setListener(OrderHistoryViewListener listener) {
        this.listener = listener;
    }

    private void initUI() {
        setLayout(new BorderLayout(10, 10));
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        filterPanel.setBorder(BorderFactory.createTitledBorder("ابزار جستجوی پیشرفته و بازه زمانی فاکتورها"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0;
        filterPanel.add(new JLabel("نام مشتری:"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 1.0;
        customerSearchField = new JTextField(12);
        filterPanel.add(customerSearchField, gbc);


        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0;
        filterPanel.add(new JLabel("کلمه کلیدی:"), gbc);

        gbc.gridx = 3; gbc.gridy = 0; gbc.weightx = 1.0;
        freeSearchField = new JTextField(12);
        filterPanel.add(freeSearchField, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        filterPanel.add(new JLabel("از تاریخ:"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 1.0;
        JPanel fromDateContainer = new JPanel(new BorderLayout(4, 0));
        fromDateContainer.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        fromDateField = new JTextField(10);
        fromDateField.setEditable(false);
        btnSelectFromDate = new JButton("📅 انتخاب");
        btnSelectFromDate.setFont(new Font("Tahoma", Font.PLAIN, 11));
        fromDateContainer.add(fromDateField, BorderLayout.CENTER);
        fromDateContainer.add(btnSelectFromDate, BorderLayout.WEST);
        filterPanel.add(fromDateContainer, gbc);

        gbc.gridx = 2; gbc.gridy = 1; gbc.weightx = 0;
        filterPanel.add(new JLabel("تا تاریخ:"), gbc);

        gbc.gridx = 3; gbc.gridy = 1; gbc.weightx = 1.0;
        JPanel toDateContainer = new JPanel(new BorderLayout(4, 0));
        toDateContainer.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        toDateField = new JTextField(10);
        toDateField.setEditable(false);
        btnSelectToDate = new JButton("📅 انتخاب");
        btnSelectToDate.setFont(new Font("Tahoma", Font.PLAIN, 11));
        toDateContainer.add(toDateField, BorderLayout.CENTER);
        toDateContainer.add(btnSelectToDate, BorderLayout.WEST);
        filterPanel.add(toDateContainer, gbc);

        gbc.gridx = 4; gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 0.1;
        searchButton = new JButton("جستجو فاکتورها");
        searchButton.setBackground(new Color(52, 152, 219));
        searchButton.setForeground(Color.WHITE);
        searchButton.setFont(new Font("Tahoma", Font.BOLD, 13));
        filterPanel.add(searchButton, gbc);

        add(filterPanel, BorderLayout.NORTH);

        String[] orderCols = {
                "ردیف", "شماره فاکتور", "نام و نام خانوادگی مشتری",
                "تاریخ ثبت", "ساعت ثبت", "تعداد اقلام",
                "مبلغ کل فاکتور (تومان)", "وضعیت سیستم"
        };

        orderTableModel = new DefaultTableModel(orderCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        orderTable = new JTable(orderTableModel);
        setupTableStyle(orderTable);
        Font smallFont = new Font("Tahoma", Font.PLAIN, 11); // نام فونت و سایز دلخواه (مثلاً 11 یا 10)
        orderTable.getTableHeader().setFont(smallFont);

        JScrollPane scrollPane = new JScrollPane(orderTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("لیست جامع سوابق خرید و فاکتورهای مشتریان"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel actionPanel = new JPanel(new BorderLayout());
        actionPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));

        JPanel rightActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightActions.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnDeleteSelected = new JButton("حذف فاکتور انتخابی");
        btnDeleteSelected.setBackground(new Color(231, 76, 60));
        btnDeleteSelected.setForeground(Color.WHITE);

        btnDeleteAll = new JButton("حذف همه فاکتورها");
        btnDeleteAll.setBackground(new Color(192, 57, 43));
        btnDeleteAll.setForeground(Color.WHITE);

        btnRefresh = new JButton("به‌روزرسانی جدول");

        rightActions.add(btnDeleteSelected);
        rightActions.add(btnDeleteAll);
        rightActions.add(btnRefresh);

        JPanel leftActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        leftActions.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnExportPdf = new JButton("خروجی فاکتور چاپی (PDF)");
        btnExportPdf.setBackground(new Color(46, 204, 113));
        btnExportPdf.setForeground(Color.WHITE);
        leftActions.add(btnExportPdf);

        actionPanel.add(rightActions, BorderLayout.EAST);
        actionPanel.add(leftActions, BorderLayout.WEST);
        add(actionPanel, BorderLayout.SOUTH);

        btnSelectFromDate.addActionListener(e -> {
            Window ancestor = SwingUtilities.getWindowAncestor(this);
            PersianDatePickerDialog dialog = new PersianDatePickerDialog((Frame) ancestor, "انتخاب تاریخ شروع (از تاریخ)");
            dialog.setVisible(true);
            if (dialog.getSelectedDate() != null) {
                fromDateField.setText(dialog.getSelectedDate());
            }
        });

        btnSelectToDate.addActionListener(e -> {
            Window ancestor = SwingUtilities.getWindowAncestor(this);
            PersianDatePickerDialog dialog = new PersianDatePickerDialog((Frame) ancestor, "انتخاب تاریخ پایان (تا تاریخ)");
            dialog.setVisible(true);
            if (dialog.getSelectedDate() != null) {
                toDateField.setText(dialog.getSelectedDate());
            }
        });

        searchButton.addActionListener(e -> {
            if (listener != null) {
                listener.onSearchOrders(
                        customerSearchField.getText().trim(),
                        fromDateField.getText().trim(),
                        toDateField.getText().trim(),
                        freeSearchField.getText().trim()
                );
            }
        });

        orderTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = orderTable.getSelectedRow();
                if (row >= 0 && listener != null) {
                    String orderId = (String) orderTableModel.getValueAt(row, 1);
                    listener.onSelectOrder(orderId);
                }
            }
        });

        btnDeleteSelected.addActionListener(e -> {
            int row = orderTable.getSelectedRow();
            if (row >= 0 && listener != null) {
                String orderId = (String) orderTableModel.getValueAt(row, 1);
                listener.onDeleteSelectedOrder(orderId);
            } else {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک فاکتور را انتخاب کنید.", "توجه", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnDeleteAll.addActionListener(e -> { if (listener != null) listener.onDeleteAllOrders(); });
        btnRefresh.addActionListener(e -> { if (listener != null) listener.onRefreshOrders(); });
        btnExportPdf.addActionListener(e -> { if (listener != null) listener.onExportPdf(); });
    }

    private void setupTableStyle(JTable table) {
        table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        table.setRowHeight(32);
        table.setFont(new Font("Tahoma", Font.PLAIN, 13));
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.setDefaultRenderer(Object.class, centerRenderer);
        if (table.getTableHeader() != null) {
            table.getTableHeader().setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
            table.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 13));
            table.getTableHeader().setPreferredSize(new Dimension(0, 35));
        }
    }

    public void updateOrderTable(List<Order> orders, List<Customer> allCustomers) {
        orderTableModel.setRowCount(0);
        int rowNum = 1;
        for (Order o : orders) {
            String customerName = "مشتری ناشناس";
            if (o.getCustomerId() != null && allCustomers != null) {
                customerName = allCustomers.stream()
                        .filter(c -> c.getId() != null && c.getId().equals(o.getCustomerId()))
                        .map(c -> c.getFirstName() + " " + c.getLastName())
                        .findFirst()
                        .orElse("کد مشتری: " + o.getCustomerId());
            }
            int itemsCount = (o.getItems() != null) ? o.getItems().size() : 0;

            String datePart = "---";
            String timePart = "---";
            if (o.getOrderDate() != null && !o.getOrderDate().isBlank()) {
                String shamsiDateTime = com.storemanagement.util.DateUtils.convertMiladiToShamsi(o.getOrderDate());
                String[] parts = shamsiDateTime.split(" ");
                if (parts.length > 0) datePart = parts[0];
                if (parts.length > 1) timePart = parts[1];
            }

            orderTableModel.addRow(new Object[]{
                    rowNum++,
                    o.getId(),
                    customerName,
                    datePart,
                    timePart,
                    itemsCount + " قلم",
                    String.format("%,d", o.getTotalAmount()),
                    "تایید شده"
            });
        }
    }
}