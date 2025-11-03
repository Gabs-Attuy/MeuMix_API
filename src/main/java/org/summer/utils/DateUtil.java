package org.summer.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtil {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final LocalDate now = LocalDate.now();

    public static String startOfMonth() { return now.withDayOfMonth(1).format(FORMATTER); }

    public static String endOfMonth() { return now.withDayOfMonth(now.lengthOfMonth()).format(FORMATTER); }
}
