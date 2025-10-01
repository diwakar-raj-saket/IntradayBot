package com.trading.intraday.util;

import java.time.*;


public class TimeUtil {
    public static ZonedDateTime now(String tz) {
        return ZonedDateTime.now(ZoneId.of(tz));
    }
    public static boolean isBetween(ZonedDateTime now, String startHHmm, String endHHmm) {
        LocalTime start = LocalTime.parse(startHHmm);
        LocalTime end = LocalTime.parse(endHHmm);
        LocalTime cur = now.toLocalTime();
        return !cur.isBefore(start) && !cur.isAfter(end);
    }
}
