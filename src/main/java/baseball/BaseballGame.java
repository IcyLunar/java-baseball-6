package baseball;

class BaseballGame {
    private boolean isGameEnd = false;

    private final BaseballNumbers answer;
    BaseballGame(BaseballNumbers baseballNumbers) {
         this.answer = baseballNumbers;
    }

    BaseballCompareResult judge(BaseballNumbers guessNumber) {
        BaseballCompareResult compare = answer.compare(guessNumber);
        if (compare.isGameEndResult()) {
            isGameEnd = true;
        }
        return compare;
    }

    public boolean isGameEnd() {
        return this.isGameEnd;
    }
}
