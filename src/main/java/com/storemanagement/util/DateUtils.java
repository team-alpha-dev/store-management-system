package com.storemanagement.util;

import com.ibm.icu.util.PersianCalendar;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtils {
    private static final String DATE_PATTERN="yyy/MM/dd";
    private static final String DATETIME_PATTERN="yyy/MM/dd HH:mm:ss";

    private DateUtils(){

    }
    public static String getCurrentDate(){
        PersianCalendar calendar=new PersianCalendar();
        Date date=calendar.getTime();
        return new SimpleDateFormat(DATE_PATTERN).format(date);


    }
    public static String getCurrentDateTime(){
        PersianCalendar calendar=new PersianCalendar();
        Date date=calendar.getTime();
        return new SimpleDateFormat(DATETIME_PATTERN).format(date);

    }
    public static boolean isDateRange(String target, String start, String end){
        return target.compareTo(start)>=0 && target.compareTo(end)<=0 ;




    }



}
