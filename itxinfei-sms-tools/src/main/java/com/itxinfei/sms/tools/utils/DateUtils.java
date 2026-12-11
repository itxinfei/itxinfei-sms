package com.itxinfei.sms.tools.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * 时间转换工具。
 */
public final class DateUtils {

    public static final String DEFAULT_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    public static final String DEFAULT_TIME_FORMAT = "HH:mm:ss";
    public static final String COMPACT_DATE_TIME_FORMAT = "yyyyMMddHHmmss";
    public static final String MONTH_DAY_FORMAT = "M.d";

    private static final String[] PARSE_PATTERNS = new String[]{
            DEFAULT_DATE_TIME_FORMAT,
            DEFAULT_DATE_FORMAT,
            COMPACT_DATE_TIME_FORMAT,
            "yyyy/MM/dd HH:mm:ss",
            "yyyy/MM/dd"
    };

    private DateUtils() {
    }

    private static DateTimeFormatter formatter(String pattern) {
        return DateTimeFormatter.ofPattern(pattern);
    }

    /** 按指定格式格式化 LocalDateTime。 */
    public static String format(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return null;
        }
        return dateTime.format(formatter(pattern));
    }

    /** 按指定格式格式化 Date。 */
    public static String format(Date date, String pattern) {
        if (date == null) {
            return null;
        }
        return format(date2LocalDateTime(date), pattern);
    }

    public static String formatAsDateTime(LocalDateTime dateTime) {
        return format(dateTime, DEFAULT_DATE_TIME_FORMAT);
    }

    public static String formatAsDateTime(Date date) {
        return format(date, DEFAULT_DATE_TIME_FORMAT);
    }

    public static String formatAsDate(LocalDateTime dateTime) {
        return format(dateTime, DEFAULT_DATE_FORMAT);
    }

    public static String formatAsDate(Date date) {
        return format(date, DEFAULT_DATE_FORMAT);
    }

    public static String format(Date date) {
        return format(date, DEFAULT_DATE_TIME_FORMAT);
    }

    /** 解析常见格式的字符串为 Date，无法解析时返回 null。 */
    public static Date parseAsDate(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        String value = text.trim();
        for (String pattern : PARSE_PATTERNS) {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            sdf.setLenient(false);
            try {
                return sdf.parse(value);
            } catch (ParseException ignored) {
                // 继续尝试下一种格式
            }
        }
        return null;
    }

    /** 解析常见格式的字符串为 LocalDateTime，无法解析时返回 null。 */
    public static LocalDateTime parseAsLocalDateTime(String text) {
        return date2LocalDateTime(parseAsDate(text));
    }

    /** 解析 yyyy-MM-dd HH:mm:ss 为 LocalDateTime，无法解析时返回 null。 */
    public static LocalDateTime parse(String text) {
        return parseAsLocalDateTime(text);
    }

    public static String parse(LocalDateTime dateTime) {
        return formatAsDateTime(dateTime);
    }

    public static LocalDateTime date2LocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(date.getTime()), ZoneId.systemDefault());
    }

    public static Date localDateTime2Date(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        return Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static LocalDate date2LocalDate(Date date) {
        if (date == null) {
            return null;
        }
        return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /** 当前时间 yyyy-MM-dd HH:mm:ss。 */
    public static String now() {
        return formatAsDateTime(LocalDateTime.now());
    }

    /** 当天开始时间 00:00:00。 */
    public static LocalDateTime beginOfDay(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.toLocalDate().atStartOfDay();
    }

    /** 当天结束时间 23:59:59。 */
    public static LocalDateTime endOfDay(LocalDateTime dateTime) {
        return dateTime == null ? null : dateTime.toLocalDate().atTime(23, 59, 59);
    }
}