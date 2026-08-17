package baseball;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

class BaseballGame {
    private final BaseballNumbers answer;
    BaseballGame(BaseballNumbers baseballNumbers) {
         this.answer = baseballNumbers;
    }

    BaseballCompareResult judge(BaseballNumbers guessNumber) {
        return answer.compare(guessNumber);
    }
}
