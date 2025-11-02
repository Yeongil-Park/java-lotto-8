package lotto.global.error;

public enum ErrorMessage {
    NOT_NUMERIC("[ERROR] 구입 금액은 숫자여야 합니다."),
    NOT_DIVISIBLE_BY_LOTTO_PRICE("[ERROR] 구입 금액은 1,000원 단위여야 합니다."),
    INVALID_LOTTO_NUMBER_COUNT("[ERROR] 로또 번호는 6개여야 합니다.");

    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}