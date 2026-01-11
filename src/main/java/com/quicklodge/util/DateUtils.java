package com.quicklodge.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateUtils {
    
    public static long calculateDaysBetween(LocalDate startDate, LocalDate endDate) {
        return ChronoUnit.DAYS.between(startDate, endDate);
    }
    
    public static boolean isDateInRange(LocalDate date, LocalDate startDate, LocalDate endDate) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }
    
    public static boolean isDateRangeOverlapping(LocalDate start1, LocalDate end1, 
                                                  LocalDate start2, LocalDate end2) {
        return start1.isBefore(end2) && start2.isBefore(end1);
    }
    
    private DateUtils() {
    }
}
