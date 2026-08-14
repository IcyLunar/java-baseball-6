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

    public boolean isGameEnd() {
        return isGameEnd;
    }
}
