package lotto.controller;

import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        // 1. 구입 금액 입력
        int purchaseAmount = inputView.readPurchaseAmount();

        // 2. 로또 발행
        List<Lotto> lottos = lottoService.issueLottos(purchaseAmount);

        // 3. 발행된 로또 출력
        outputView.printLottos(lottos);

        // 4. 당첨 번호 입력
        List<Integer> winningNumbers = inputView.readWinningNumbers();

        // 5. 보너스 번호 입력
        int bonusNumber = inputView.readBonusNumber();

        // 6. WinningLotto 생성
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // 7. 당첨 결과 계산
        lottoService.setIssuedLottos(lottos);
        List<Rank> results = lottoService.calculateResults(winningLotto);

        // 8. 등수별 통계 집계
        Map<Rank, Integer> statistics = results.stream()
                .collect(Collectors.toMap(rank -> rank, rank -> 1, Integer::sum));

        // 9. 수익률 계산
        double yield = lottoService.calculateYield(statistics, purchaseAmount);

        // 10. 결과 출력
        outputView.printStatistics(statistics, yield);
    }
}
