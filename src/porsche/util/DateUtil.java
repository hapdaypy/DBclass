package porsche.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class DateUtil {

    private DateUtil() {
    }

    public static LocalDate requireDate(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + "을 입력하세요.");
        }

        return parseDate(value, fieldName);
    }

    public static LocalDate optionalDate(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        return parseDate(value, fieldName);
    }

    public static String format(LocalDate date) {
        return date == null ? "" : date.toString();
    }

    private static LocalDate parseDate(String value, String fieldName) {
        try {
            return LocalDate.parse(value.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(fieldName + "은 yyyy-MM-dd 형식으로 입력해야 합니다.");
        }
    }
}
