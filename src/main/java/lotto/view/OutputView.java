package lotto.view;

public class OutputView {
    public static void printErrorMessage(String message) {
        System.out.println(message);
    }

    public static void printLottoCount(int count) {
        System.out.println(); // 실행 결과 예시에 따라 한 줄 띄움
        System.out.println(count + "개를 구매했습니다.");
    }
}