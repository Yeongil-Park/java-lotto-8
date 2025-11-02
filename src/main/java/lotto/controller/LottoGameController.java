package lotto.controller;

import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGameController {

    private final LottoService lottoService;

    public LottoGameController() {
        this.lottoService = new LottoService();
    }

    public void run() {
        PurchaseAmount purchaseAmount = getPurchaseAmount();
        Lottos lottos = lottoService.issueLottos(purchaseAmount);

        OutputView.printLottoCount(lottos.getLottoCount());
    }

    private PurchaseAmount getPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.readPurchaseAmount();
                return new PurchaseAmount(input);
            } catch (IllegalArgumentException e) {
                OutputView.printErrorMessage(e.getMessage());
            }
        }
    }
}