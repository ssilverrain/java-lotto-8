package lotto.domain;

import java.util.List;

public class WinningLotto {
    private final List<Integer> numbers;

    public WinningLotto(List<Integer> numbers) {
        // TODO: 검증 로직 추가 예정
        this.numbers = numbers;
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}
