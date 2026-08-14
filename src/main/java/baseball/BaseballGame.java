package baseball;

public class BaseballGame {
    private final BaseballGameNumbers answer;
    private boolean isGameEnd = false;

    public BaseballGame(BaseballGameNumbers baseballGameNumbers) {
        answer = baseballGameNumbers;
    }

    private record BaseballGameResult(int strike, int ball){};

    public String interaction(BaseballGameNumbers guessNumber) {
        BaseballGameResult guessResult = getGuessResult(guessNumber);

        if (guessResult.strike() == 3) {
            isGameEnd = true;
        }

        return buildInteractiveOutput(guessResult.strike, guessResult.ball);
    }

    private BaseballGameResult getGuessResult(BaseballGameNumbers guessNumbers) {
        int strike = 0;
        int ball = 0;
        for (int i=0; i<BaseballGameNumbers.NUMBER_SIZE; i++) {
            for (int j=0; j<BaseballGameNumbers.NUMBER_SIZE; j++) {
                if (guessNumbers.get(i) != answer.get(j)) {
                    continue;
                }
                if (i == j) {
                    strike++;
                    continue;
                }
                ball++;
            }
        }
        return new BaseballGameResult(strike, ball);
    }

    private static String buildInteractiveOutput(int strike, int ball) {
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

    public boolean isGameEnd() {
        return isGameEnd;
    }
}
