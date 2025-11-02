package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.IntStream;
import lotto.Lotto;
import lotto.domain.Lottos;
import lotto.domain.PurchaseAmount;

public class LottoService {

    public Lottos issueLottos(PurchaseAmount purchaseAmount) {
        int lottoCount = purchaseAmount.calculateLottoCount();
        List<Lotto> issuedLottos = IntStream.range(0, lottoCount)
                .mapToObj(i -> createLotto())
                .toList();
        return new Lottos(issuedLottos);
    }

    private Lotto createLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }
}