package com.practice.ch11;

import com.practice.common.Check;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * J11-2 · Java-11 日期
 * 文档原话：Date —— 日期对象，接收一个日期数据时，用 Date 来接收；
 *           Calendar —— 类似前端中的 dayjs 库，用于处理日期。
 */
public class J11Date {

    /**
     * 返回 date 之后 days 天的时间；days 可以为负数；不要修改传入的 date 对象。
     * 提示：Calendar.getInstance() → setTime(date) → add(Calendar.DAY_OF_MONTH, days) → getTime()。
     */
    public static Date addDays(Date date, int days) {
        // TODO
        return date;
    }

    /**
     * 将 "yyyy-MM-dd HH:mm:ss" 格式的字符串解析为 Date；格式不合法或为 null 返回 null。
     * 提示：SimpleDateFormat.parse 会抛 ParseException（受检异常），用 try/catch 处理。
     */
    public static Date parse(String text) {
        // TODO
        return null;
    }

    /**
     * 格式化为 "yyyy-MM-dd"；date 为 null 返回 null。
     */
    public static String format(Date date) {
        // TODO
        return null;
    }

    /**
     * 返回 end 与 start 相差的整天数（已按天对齐；end 早于 start 返回负数）。
     * 提示：毫秒差 / 86400000L。
     */
    public static int daysBetween(Date start, Date end) {
        // TODO
        return 0;
    }

    /**
     * 判断闰年：能被 4 整除且不能被 100 整除，或者能被 400 整除。
     */
    public static boolean isLeapYear(int year) {
        // TODO
        return false;
    }

    public static void main(String[] args) {
        Check.begin("J11 日期：Date / Calendar / SimpleDateFormat");

        Date d = parse("2026-01-31 10:00:00");
        Check.eq("parse 正常", format(d), "2026-01-31");
        Check.eq("parse 非法格式返回 null", parse("2026/01/31"), null);
        Check.eq("parse null 返回 null", parse(null), null);

        Check.eq("addDays +1 跨月", format(addDays(d, 1)), "2026-02-01");
        Check.eq("addDays +30", format(addDays(d, 30)), "2026-03-02");
        Check.eq("addDays -1", format(addDays(d, -1)), "2026-01-30");
        Check.eq("addDays 不修改入参", format(d), "2026-01-31");

        Check.eq("daysBetween 1 月 30 天",
                daysBetween(parse("2026-01-01 00:00:00"), parse("2026-01-31 00:00:00")), 30);
        Check.eq("daysBetween 2026 平年 2 月",
                daysBetween(parse("2026-02-28 00:00:00"), parse("2026-03-01 00:00:00")), 1);
        Check.eq("daysBetween 负数",
                daysBetween(parse("2026-03-01 00:00:00"), parse("2026-02-28 00:00:00")), -1);

        Check.isTrue("2024 是闰年", isLeapYear(2024));
        Check.isTrue("2026 不是闰年", !isLeapYear(2026));
        Check.isTrue("2000 是闰年", isLeapYear(2000));
        Check.isTrue("1900 不是闰年", !isLeapYear(1900));

        Check.end();
    }
}
