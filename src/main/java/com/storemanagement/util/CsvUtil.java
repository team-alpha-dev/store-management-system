package com.storemanagement.util;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CsvUtil {

    private static final Logger LOGGER = Logger.getLogger(CsvUtil.class.getName());

    public static void exportTableToCsv(String defaultFileName, DefaultTableModel model, Component parent) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("ذخیره فایل اکسل (CSV)");
        fileChooser.setSelectedFile(new File(defaultFileName + ".csv"));

        if (fileChooser.showSaveDialog(parent) == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            if (!file.getName().toLowerCase().endsWith(".csv")) {
                file = new File(file.getParentFile(), file.getName() + ".csv");
            }

            try (BufferedWriter writer = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8))) {

                writer.write("\uFEFF");

                writer.write("sep=,\n");

                for (int col = 0; col < model.getColumnCount(); col++) {
                    String columnName = model.getColumnName(col).replace("\"", "\"\"");
                    writer.write("\"" + columnName + "\"");
                    if (col < model.getColumnCount() - 1) writer.write(",");
                }
                writer.write("\n");

                // نوشتن سطرها
                for (int row = 0; row < model.getRowCount(); row++) {
                    for (int col = 0; col < model.getColumnCount(); col++) {
                        String value = String.valueOf(model.getValueAt(row, col));

                        if (value.contains("تومان")) {
                            value = value.replace(" تومان", "").replace(",", "").trim();
                        }

                        String sanitizedValue = value.replace("\"", "\"\"");
                        writer.write("\"" + sanitizedValue + "\"");

                        if (col < model.getColumnCount() - 1) writer.write(",");
                    }
                    writer.write("\n");
                }

                JOptionPane.showMessageDialog(parent, "فایل اکسل با موفقیت تفکیک و ذخیره شد.", "عملیات موفق", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                LOGGER.log(Level.SEVERE, "خطا در فرآیند تولید فایل اکسل", ex);
                JOptionPane.showMessageDialog(parent, "خطا در ذخیره فایل اکسل: " + ex.getMessage(), "خطا", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}