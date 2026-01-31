package common.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

/**
 * DateHelper - Utility class for date operations
 */
public class DateHelper {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    /**
     * Parse a date string to LocalDate
     */
    public static LocalDate parseDate(String dateStr) throws DateTimeParseException {
        return LocalDate.parse(dateStr, FORMATTER);
    }

    /**
     * Format a LocalDate to string
     */
    public static String formatDate(LocalDate date) {
        return date.format(FORMATTER);
    }

    /**
     * Calculate number of days between two dates
     */
    public static long daysBetween(LocalDate start, LocalDate end) {
        return ChronoUnit.DAYS.between(start, end);
    }

    /**
     * Check if a date is valid and not in the past
     */
    public static boolean isValidFutureDate(LocalDate date) {
        return !date.isBefore(LocalDate.now());
    }

    /**
     * Check if check-out date is after check-in date
     */
    public static boolean isValidDateRange(LocalDate checkIn, LocalDate checkOut) {
        return checkOut.isAfter(checkIn);
    }

    /**
     * Get current date
     */
    public static LocalDate getCurrentDate() {
        return LocalDate.now();
    }

    /**
     * Get current date as formatted string
     */
    public static String getCurrentDateString() {
        return formatDate(LocalDate.now());
    }

    /**
     * Check if two date ranges overlap
     */
    public static boolean doDateRangesOverlap(LocalDate start1, LocalDate end1, LocalDate start2, LocalDate end2) {
        return !end1.isBefore(start2) && !end2.isBefore(start1);
    }
}
