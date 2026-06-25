package com.storemanagement.view;

import com.ibm.icu.util.PersianCalendar;
import javax.swing.*;
import java.awt.*;

public class PersianDatePickerDialog extends JDialog {
    private int currentYear;
    private int currentMonth;
    private int selectedDay = -1;
    private String finalDate = null;

    private JComboBox<Integer> yearCombo;
    private JComboBox<String> monthCombo;
    private JSpinner hourSpinner;
    private JSpinner minuteSpinner;
    private JPanel daysPanel;
    private JButton btnConfirm;
    private JButton btnCancel;
    private JButton selectedButton = null;

    private static final String[] MONTH_NAMES = {
            "فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
            "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"
    };

    private static final String[] WEEK_DAYS = {
            "ش", "ی", "د", "س", "چ", "پ", "ج"
    };

    public PersianDatePickerDialog(Frame owner, String title) {
        super(owner, title, true);
        setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        PersianCalendar now = new PersianCalendar();
        currentYear = now.get(PersianCalendar.YEAR);
        currentMonth = now.get(PersianCalendar.MONTH);
        selectedDay = now.get(PersianCalendar.DAY_OF_MONTH);

        initUI();
        setResizable(false);
        pack();
        setLocationRelativeTo(owner);
    }

    private void initUI() {
        setLayout(new BorderLayout(5, 8));

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        controlPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        monthCombo = new JComboBox<>(MONTH_NAMES);
        monthCombo.setSelectedIndex(currentMonth);
        monthCombo.setFont(new Font("Tahoma", Font.PLAIN, 12));
        monthCombo.addActionListener(e -> {
            currentMonth = monthCombo.getSelectedIndex();
            updateDaysGrid();
        });

        Integer[] years = new Integer[16];
        int startYear = currentYear - 10;
        for (int i = 0; i < 16; i++) {
            years[i] = startYear + i;
        }
        yearCombo = new JComboBox<>(years);
        yearCombo.setSelectedItem(currentYear);
        yearCombo.setFont(new Font("Tahoma", Font.PLAIN, 12));
        yearCombo.addActionListener(e -> {
            currentYear = (Integer) yearCombo.getSelectedItem();
            updateDaysGrid();
        });

        controlPanel.add(new JLabel("ماه:"));
        controlPanel.add(monthCombo);
        controlPanel.add(new JLabel("سال:"));
        controlPanel.add(yearCombo);
        add(controlPanel, BorderLayout.NORTH);

        JPanel calendarWrapper = new JPanel(new BorderLayout(0, 5));
        calendarWrapper.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        calendarWrapper.setBorder(BorderFactory.createEmptyBorder(0, 10, 5, 10));

        JPanel weekHeaderPanel = new JPanel(new GridLayout(1, 7));
        weekHeaderPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        for (String day : WEEK_DAYS) {
            JLabel label = new JLabel(day, SwingConstants.CENTER);
            label.setFont(new Font("Tahoma", Font.BOLD, 12));
            if (day.equals("ج")) {
                label.setForeground(new Color(231, 76, 60));
            }
            weekHeaderPanel.add(label);
        }
        calendarWrapper.add(weekHeaderPanel, BorderLayout.NORTH);

        daysPanel = new JPanel(new GridLayout(6, 7, 3, 3));
        daysPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        calendarWrapper.add(daysPanel, BorderLayout.CENTER);

        // --- 🟢 بخش جدید: ساخت پنل انتخاب ساعت و دقیقه ---
        JPanel timePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        timePanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        timePanel.setBorder(BorderFactory.createTitledBorder("انتخاب زمان"));

        PersianCalendar timeCal = new PersianCalendar();
        int currentHour = timeCal.get(PersianCalendar.HOUR_OF_DAY);
        int currentMinute = timeCal.get(PersianCalendar.MINUTE);

        SpinnerNumberModel hourModel = new SpinnerNumberModel(currentHour, 0, 23, 1);
        SpinnerNumberModel minuteModel = new SpinnerNumberModel(currentMinute, 0, 59, 1);

        hourSpinner = new JSpinner(hourModel);
        minuteSpinner = new JSpinner(minuteModel);

        hourSpinner.setEditor(new JSpinner.NumberEditor(hourSpinner, "00"));
        minuteSpinner.setEditor(new JSpinner.NumberEditor(minuteSpinner, "00"));

        timePanel.add(new JLabel("ساعت:"));
        timePanel.add(hourSpinner);
        timePanel.add(new JLabel(" : "));
        timePanel.add(minuteSpinner);

        // ترکیب تقویم و بخش زمان در یک کانتینر مرکزی
        JPanel centerContainer = new JPanel(new BorderLayout(0, 5));
        centerContainer.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        centerContainer.add(calendarWrapper, BorderLayout.CENTER);
        centerContainer.add(timePanel, BorderLayout.SOUTH);

        add(centerContainer, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        btnConfirm = new JButton("تایید تاریخ و زمان");
        btnConfirm.setBackground(new Color(46, 204, 113));
        btnConfirm.setForeground(Color.WHITE);
        btnConfirm.setFont(new Font("Tahoma", Font.BOLD, 12));

        btnCancel = new JButton("انصراف");
        btnCancel.setBackground(new Color(192, 57, 43));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFont(new Font("Tahoma", Font.PLAIN, 12));

        bottomPanel.add(btnConfirm);
        bottomPanel.add(btnCancel);
        add(bottomPanel, BorderLayout.SOUTH);

        btnConfirm.addActionListener(e -> {
            if (selectedDay > 0) {
                int hour = (int) hourSpinner.getValue();
                int minute = (int) minuteSpinner.getValue();
                // خروجی نهایی به ساختار: YYYY/MM/DD HH:mm تبدیل می‌شود
                finalDate = String.format("%04d/%02d/%02d %02d:%02d", currentYear, currentMonth + 1, selectedDay, hour, minute);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "لطفاً ابتدا یک روز را انتخاب کنید.", "توجه", JOptionPane.WARNING_MESSAGE);
            }
        });

        btnCancel.addActionListener(e -> {
            finalDate = null;
            dispose();
        });

        updateDaysGrid();
    }

    private void updateDaysGrid() {
        daysPanel.removeAll();

        PersianCalendar cal = new PersianCalendar();
        cal.set(PersianCalendar.YEAR, currentYear);
        cal.set(PersianCalendar.MONTH, currentMonth);
        cal.set(PersianCalendar.DAY_OF_MONTH, 1);

        int icuDayOfWeek = cal.get(PersianCalendar.DAY_OF_WEEK);
        int startOffset = 0;
        if (icuDayOfWeek == PersianCalendar.SATURDAY) startOffset = 0;
        else if (icuDayOfWeek == PersianCalendar.SUNDAY) startOffset = 1;
        else if (icuDayOfWeek == PersianCalendar.MONDAY) startOffset = 2;
        else if (icuDayOfWeek == PersianCalendar.TUESDAY) startOffset = 3;
        else if (icuDayOfWeek == PersianCalendar.WEDNESDAY) startOffset = 4;
        else if (icuDayOfWeek == PersianCalendar.THURSDAY) startOffset = 5;
        else if (icuDayOfWeek == PersianCalendar.FRIDAY) startOffset = 6;

        int maxDays = cal.getActualMaximum(PersianCalendar.DAY_OF_MONTH);

        for (int i = 0; i < startOffset; i++) {
            daysPanel.add(new JLabel(""));
        }

        PersianCalendar today = new PersianCalendar();
        for (int day = 1; day <= maxDays; day++) {
            final int dayNum = day;
            JButton dayButton = new JButton(String.valueOf(day));
            dayButton.setFont(new Font("Tahoma", Font.PLAIN, 12));
            dayButton.setMargin(new Insets(2, 2, 2, 2));
            dayButton.setPreferredSize(new Dimension(38, 32));

            if (selectedDay == dayNum) {
                dayButton.setBackground(new Color(52, 152, 219));
                dayButton.setForeground(Color.WHITE);
                selectedButton = dayButton;
            } else if (today.get(PersianCalendar.YEAR) == currentYear &&
                    today.get(PersianCalendar.MONTH) == currentMonth &&
                    today.get(PersianCalendar.DAY_OF_MONTH) == dayNum) {
                dayButton.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 2));
            }

            dayButton.addActionListener(e -> {
                if (selectedButton != null) {
                    selectedButton.setBackground(UIManager.getColor("Button.background"));
                    selectedButton.setForeground(UIManager.getColor("Button.foreground"));
                    if (today.get(PersianCalendar.YEAR) == currentYear &&
                            today.get(PersianCalendar.MONTH) == currentMonth &&
                            selectedButton.getText().equals(String.valueOf(today.get(PersianCalendar.DAY_OF_MONTH)))) {
                        selectedButton.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 2));
                    } else {
                        selectedButton.setBorder(UIManager.getBorder("Button.border"));
                    }
                }

                dayButton.setBackground(new Color(52, 152, 219));
                dayButton.setForeground(Color.WHITE);
                selectedButton = dayButton;
                selectedDay = dayNum;
            });
            daysPanel.add(dayButton);
        }

        int totalCells = startOffset + maxDays;
        while (totalCells < 42) {
            daysPanel.add(new JLabel(""));
            totalCells++;
        }

        daysPanel.revalidate();
        daysPanel.repaint();
    }

    public String getSelectedDate() {
        return finalDate;
    }
}