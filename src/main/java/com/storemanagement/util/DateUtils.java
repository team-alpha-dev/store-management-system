package com.storemanagement.util;

import com.ibm.icu.util.PersianCalendar;

public class DateUtils {
    private static final String DATE_PATTERN = "%04d/%02d/%02d";
    private static final String DATETIME_PATTERN = "%04d/%02d/%02d %02d:%02d:%02d";

    private DateUtils() {
    }

    public static String getCurrentDate() {
        PersianCalendar calendar = new PersianCalendar();
        int year = calendar.get(PersianCalendar.YEAR);
        int month = calendar.get(PersianCalendar.MONTH) + 1;
        int day = calendar.get(PersianCalendar.DAY_OF_MONTH);
        return String.format(DATE_PATTERN, year, month, day);
    }

    public static String getCurrentDateTime() {
        PersianCalendar calendar = new PersianCalendar();
        int year = calendar.get(PersianCalendar.YEAR);
        int month = calendar.get(PersianCalendar.MONTH) + 1;
        int day = calendar.get(PersianCalendar.DAY_OF_MONTH);
        int hour = calendar.get(PersianCalendar.HOUR_OF_DAY);
        int minute = calendar.get(PersianCalendar.MINUTE);
        int second = calendar.get(PersianCalendar.SECOND);
        return String.format(DATETIME_PATTERN, year, month, day, hour, minute, second);
    }

    public static boolean isDateRange(String target, String start, String end) {
        String targetShamsi = convertMiladiToShamsi(target);
        String startShamsi = convertMiladiToShamsi(start);
        String endShamsi = convertMiladiToShamsi(end);
        return targetShamsi.compareTo(startShamsi) >= 0 && targetShamsi.compareTo(endShamsi) <= 0;
    }

    public static String convertMiladiToShamsi(String miladiStr) {
        if (miladiStr == null || miladiStr.isBlank() || miladiStr.contains("---")) return miladiStr;
        try {
            String[] parts = miladiStr.trim().split(" ");
            String datePart = parts[0];
            String timePart = parts.length > 1 ? parts[1] : "";

            String[] dateElements = datePart.split("/");
            if (dateElements.length != 3) return miladiStr;

            int year = Integer.parseInt(dateElements[0]);
            int month = Integer.parseInt(dateElements[1]) - 1;
            int day = Integer.parseInt(dateElements[2]);

            if (year < 1500) return miladiStr;

            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.set(year, month, day);

            PersianCalendar pCal = new PersianCalendar(cal.getTime());
            int pYear = pCal.get(PersianCalendar.YEAR);
            int pMonth = pCal.get(PersianCalendar.MONTH) + 1;
            int pDay = pCal.get(PersianCalendar.DAY_OF_MONTH);

            String shamsiDate = String.format("%04d/%02d/%02d", pYear, pMonth, pDay);
            return timePart.isEmpty() ? shamsiDate : shamsiDate + " " + timePart;
        } catch (Exception e) {
            return miladiStr;
        }
    }
}