package lotto.controller;

import lotto.domain.Lotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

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

        //  당첨 번호 입력 및 결과 계산 추가 예정
    }
}
