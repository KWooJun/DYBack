package com.dongyoung.mes.util;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class MmCalculationUtil {

    // 특정 기간과 M/M 값을 기준으로 월별 M/M 비율을 자동으로 나눠주는 유틸 함수
    public static Map<YearMonth, Double> splitMmByWorkingDays(
            LocalDate start, LocalDate end, Float manMonth,
            Set<LocalDate> holidaySet, Set<LocalDate> weekendSet) {

        Map<YearMonth, Long> workingDaysPerMonth = new LinkedHashMap<>();
        long totalWorkingDays = 0;

        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            if (!holidaySet.contains(date) && !weekendSet.contains(date)) {
                YearMonth ym = YearMonth.from(date);
                workingDaysPerMonth.merge(ym, 1L, Long::sum);
                totalWorkingDays++;
            }
        }

        Map<YearMonth, Double> result = new LinkedHashMap<>();
        for (Map.Entry<YearMonth, Long> entry : workingDaysPerMonth.entrySet()) {
            double ratio = (double) entry.getValue() / totalWorkingDays;
            double rounded = Math.round(ratio * manMonth * 100.0) / 100.0; // 소수점 둘째자리 반올림
            result.put(entry.getKey(), rounded);
        }

        return result;
    }


    /*public static Map<YearMonth, Double> splitMmByMonthDouble(
            LocalDate start, LocalDate end, Float manMonth) {

        long totalDays = ChronoUnit.DAYS.between(start, end) + 1;
        Map<YearMonth, Long> daysPerMonth = new LinkedHashMap<>();

        LocalDate cursor = start;
        while (!cursor.isAfter(end)) {
            YearMonth ym = YearMonth.from(cursor);
            LocalDate lastOfMonth = ym.atEndOfMonth();
            LocalDate rangeEnd = lastOfMonth.isBefore(end) ? lastOfMonth : end;
            long days = ChronoUnit.DAYS.between(cursor, rangeEnd) + 1;
            daysPerMonth.merge(ym, days, Long::sum);
            cursor = rangeEnd.plusDays(1);
        }

        Map<YearMonth, Double> result = new LinkedHashMap<>();
        for (Map.Entry<YearMonth, Long> entry : daysPerMonth.entrySet()) {
            double ratio = (double) entry.getValue() / (double) totalDays;
            result.put(entry.getKey(), ratio * manMonth);
        }
        return result;
    }*/

    /*public static Map<YearMonth, BigDecimal> splitMmByMonth(LocalDate start, LocalDate end, BigDecimal totalMm) {
        Map<YearMonth, Long> daysPerMonth = new LinkedHashMap<>();
        long totalDays = ChronoUnit.DAYS.between(start, end) + 1;

        LocalDate cursor = start;
        while (!cursor.isAfter(end)) {
            YearMonth ym = YearMonth.from(cursor);
            LocalDate lastOfMonth = ym.atEndOfMonth();
            LocalDate rangeEnd = lastOfMonth.isBefore(end) ? lastOfMonth : end;
            long days = ChronoUnit.DAYS.between(cursor, rangeEnd) + 1;
            daysPerMonth.put(ym, daysPerMonth.getOrDefault(ym, 0L) + days);
            cursor = rangeEnd.plusDays(1);
        }

        Map<YearMonth, BigDecimal> result = new LinkedHashMap<>();
        for (Map.Entry<YearMonth, Long> entry : daysPerMonth.entrySet()) {
            BigDecimal ratio = BigDecimal.valueOf(entry.getValue())
                    .divide(BigDecimal.valueOf(totalDays), 5, RoundingMode.HALF_UP);
            result.put(entry.getKey(), totalMm.multiply(ratio));
        }
        return result;
    }*/



}
