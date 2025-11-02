package lotto.domain;

import lotto.util.Validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WinningLotto {


    private final List<Integer> numbers;

    public WinningLotto(List<Integer> numbers) {
        Validator.validateLottoNumbers(numbers);
        this.numbers = numbers;
    }


    public List<Integer> getNumbers() {
        return numbers;
    }
}
