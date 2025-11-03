package lotto.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;

public class LottoService {
    private final LottoMachine lottoMachine = new LottoMachine();

    private List<Lotto> issuedLottos = new ArrayList<>();

    public List<Rank> calculateResults(WinningLotto winningLotto) {
        List<Rank> results = new ArrayList<>();
        for (Lotto lotto : issuedLottos) {
            int matchCount = (int) lotto.getNumbers().stream()
                    .filter(winningLotto.getNumbers()::contains)
                    .count();
            boolean bonusMatch = lotto.getNumbers().contains(winningLotto.getBonusNumber());
            results.add(Rank.valueOf(matchCount, bonusMatch));
        }
        return results;
    }

    public List<Lotto> issueLottos(int purchaseAmount) {
        validatePurchaseAmount(purchaseAmount);
        int count = purchaseAmount / 1000;

        return lottoMachine.generateLottos(count);
    }

    private void validatePurchaseAmount(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public void setIssuedLottos(List<Lotto> issuedLottos) {
        this.issuedLottos = issuedLottos;
    }

    public void inputWinningNumbers() {}
    public String calculateResult() { return ""; }
}
