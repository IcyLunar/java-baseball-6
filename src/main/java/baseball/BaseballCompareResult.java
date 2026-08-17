package baseball;

class BaseballCompareResult {
    private final int strike;
    private final int ball;

    BaseballCompareResult(int strike, int ball) {
        this.strike = strike;
        this.ball = ball;
    }

    @Override
    public String toString() {
        if (strike == 0 && ball == 0) {
            return "낫싱";
        }

        StringBuilder stringBuilder = new StringBuilder();
        if (ball > 0) {
            stringBuilder.append(ball).append("볼");
        }

        if (ball > 0 && strike > 0) {
            stringBuilder.append(" ");
        }
        if (strike > 0) {
            stringBuilder.append(strike).append("스트라이크");
        }

        return stringBuilder.toString();
    }

    public boolean isGameEndResult() {
        return this.strike == BaseballNumbers.SIZE;
    }
}
