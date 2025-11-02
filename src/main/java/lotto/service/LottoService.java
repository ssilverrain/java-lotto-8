package lotto.service;

import java.util.List;
import lotto.domain.Lotto;

public class LottoService {
    public List<Lotto> issueLottos(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / 1000;
        return List.of(); // 이후 로또 발행 로직 추가 예정
    }

    private void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public void inputWinningNumbers() {}
    public String calculateResult() { return ""; }
}
