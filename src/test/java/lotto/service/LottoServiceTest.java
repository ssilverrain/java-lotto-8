package lotto.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoServiceTest {

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외 발생함")
    @Test
    void 구입금액_단위_검증() {
        LottoService lottoService = new LottoService();

        assertThatThrownBy(() -> lottoService.issueLottos(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }

    @DisplayName("구입 금액이 0 이하이면 예외 발생함")
    @Test
    void 구입금액_음수_예외() {
        LottoService lottoService = new LottoService();

        assertThatThrownBy(() -> lottoService.issueLottos(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR]");
    }
}