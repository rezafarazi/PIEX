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

}
