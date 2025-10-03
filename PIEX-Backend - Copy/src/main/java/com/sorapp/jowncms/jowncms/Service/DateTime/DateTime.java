package com.sorapp.jowncms.jowncms.Service.DateTime;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTime
{
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    public static String GetCurrentDateTime()
    {
        return LocalDateTime.now().format(formatter);
    }

    public static String getLastMonthDate() {
        LocalDateTime lastMonth = LocalDateTime.now()
                .minusMonths(1)
                .withDayOfMonth(1)
                .withHour(0)
                .withMinute(0)
                .withSecond(0)
                .withNano(0);
        return lastMonth.format(formatter);
    }
}
