package porsche.util;

import java.math.BigDecimal;

public class ValidationUtil {

    private ValidationUtil() {
    }

    public static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + "을 입력하세요.");
        }
        return value.trim();
    }

    public static int requireInt(String value, String fieldName) {
        requireText(value, fieldName);
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + "은 정수로 입력해야 합니다.");
        }
    }

    public static int requireNonNegativeInt(String value, String fieldName) {
        int number = requireInt(value, fieldName);
        if (number < 0) {
            throw new IllegalArgumentException(fieldName + "은 0 이상이어야 합니다.");
        }
        return number;
    }

    public static BigDecimal requirePositiveMoney(String value, String fieldName) {
        requireText(value, fieldName);
        try {
            BigDecimal money = new BigDecimal(value.trim());
            if (money.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException(fieldName + "은 0보다 커야 합니다.");
            }
            return money;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + "은 숫자로 입력해야 합니다.");
        }
    }

    public static BigDecimal zeroOrPositiveMoney(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            return BigDecimal.ZERO;
        }

        try {
            BigDecimal money = new BigDecimal(value.trim());
            if (money.compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalArgumentException(fieldName + "은 0 이상이어야 합니다.");
            }
            return money;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + "은 숫자로 입력해야 합니다.");
        }
    }

    public static String trimNullable(String value) {
        return value == null ? null : value.trim();
    }
}
