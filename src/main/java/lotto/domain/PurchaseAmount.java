package lotto.domain;

import lotto.global.error.ErrorMessage;

public class PurchaseAmount {
    private static final int LOTTO_PRICE = 1000;

    private final int amount;

    public PurchaseAmount(String input) {
        int parsedAmount = validateIsNumeric(input);
        validateIsDivisibleByLottoPrice(parsedAmount);
        this.amount = parsedAmount;
    }

    private int validateIsNumeric(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMERIC.getMessage());
        }
    }

    private void validateIsDivisibleByLottoPrice(int amount) {
        if (amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(ErrorMessage.NOT_DIVISIBLE_BY_LOTTO_PRICE.getMessage());
        }
    }

    public int getAmount() {
        return amount;
    }

    public int calculateLottoCount() {
        return amount / LOTTO_PRICE;
    }
}