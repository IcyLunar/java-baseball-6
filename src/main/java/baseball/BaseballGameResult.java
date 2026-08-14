package baseball;

public class BaseballGameResult {
    private final int strike;
    private final int ball;
    private final String resultMessage;

    public BaseballGameResult(int strike, int ball) {
        this.strike = strike;
        this.ball = ball;

        resultMessage = generateResultMessage(this.strike, this.ball);
    }

    public boolean isThreeStrike() {
        return this.strike == 3;
    }

    public String getResultMessage() {
        return this.resultMessage;
    }

    private static String generateResultMessage(int strike, int ball) {
        if (strike == 0 && ball == 0) {
            return "낫싱";
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (ball > 0) {
            stringBuilder.append(ball).append("볼 ");
        }
        if (strike > 0) {
            stringBuilder.append(strike).append("스트라이크");
        }
        return stringBuilder.toString();
    }
}
