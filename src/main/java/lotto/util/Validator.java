package lotto.util;

public class Validator {
    private static final String ERROR_PREFIX = "[ERROR] ";
    private static final int LOTTO_PRICE = 1000;

    private Validator() {}

    public static void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public static void validatePositive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException(ERROR_PREFIX + "값은 0보다 커야 합니다.");
        }
    }
}
