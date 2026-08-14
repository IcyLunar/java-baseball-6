package baseball;

public class BaseballGame {
    private final BaseballGameNumbers answer;
    private boolean isGameEnd = false;

    public BaseballGame(BaseballGameNumbers baseballGameNumbers) {
        answer = baseballGameNumbers;
    }

    public BaseballGameResult play(BaseballGameNumbers guessNumber) {
        BaseballGameResult guessResult = getGuessResult(guessNumber);

        if (guessResult.isThreeStrike()) {
            isGameEnd = true;
        }

        return guessResult;
    }

    private BaseballGameResult getGuessResult(BaseballGameNumbers guessNumbers) {
        int strike = answer.calculateStrike(guessNumbers);
        int ball = answer.calculateBall(guessNumbers);

        return new BaseballGameResult(strike, ball);
    }

    public boolean isGameEnd() {
        return isGameEnd;
    }
}
