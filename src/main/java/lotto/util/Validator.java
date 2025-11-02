package lotto.util;

public class Validator {
    private static final String ERROR_PREFIX = "[ERROR] ";

    public static void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "값은 0보다 커야 합니다.");
        }
    }
}
