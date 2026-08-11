package baseball;

public class BaseballGame implements Game{
    private final BaseballGameNumbers answer;
    private boolean isGameEnd = false;

    public BaseballGame() {
        NumberGenerator baseballGameNumberGenerator = new BaseballGameNumberGenerator();
        answer = new BaseballGameNumbers(baseballGameNumberGenerator);
    }

    @Override
    public String interaction(String string) {
        BaseballGameNumbers parsed = BaseballGameNumbers.parse(string);

        int strike = 0;
        int ball = 0;
        for (int i=0; i<BaseballGameNumbers.NUMBER_SIZE; i++) {
            for (int j=0; j<BaseballGameNumbers.NUMBER_SIZE; j++) {
                if (parsed.get(i) != answer.get(j)) {
                    continue;
                }
                if (i == j) {
                    strike++;
                    continue;
                }
                ball++;
            }
        }

        if (strike == 3) {
            isGameEnd = true;
        }

        return buildInteractiveOutput(strike, ball);
    }

    public String buildInteractiveOutput(int strike, int ball) {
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

    @Override
    public boolean isGameEnd() {
        return isGameEnd;
    }
}
