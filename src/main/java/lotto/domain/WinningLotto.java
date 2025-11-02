package lotto.domain;

import lotto.util.Validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningLotto {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final String ERROR_PREFIX = "[ERROR]";

    private final List<Integer> numbers;
    private final int bonusNumber;

    public WinningLotto(List<Integer> numbers, int bonusNumber) {
        Validator.validateLottoNumbers(numbers);
        validate(numbers, bonusNumber);
        this.numbers = numbers;
        this.bonusNumber = bonusNumber;
    }

    private void validate(List<Integer> numbers, int bonusNumber) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.contains(bonusNumber)) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }

        if (bonusNumber < MIN_NUMBER || bonusNumber > MAX_NUMBER) {
            throw new IllegalArgumentException(ERROR_PREFIX + " 보너스 번호는 1~45 사이여야 합니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public int getBonusNumber() {
        return bonusNumber;
    }
}
