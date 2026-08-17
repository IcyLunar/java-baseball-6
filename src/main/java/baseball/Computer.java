package baseball;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;

class Computer {
    private final List<Integer> answer;
    Computer() {
        answer = new ArrayList<>();

        while (answer.size() < 3) {
            int randomNumber = Randoms.pickNumberInRange(1, 9);
            if (answer.contains(randomNumber)) continue;

            answer.add(randomNumber);
        }
    }

    Computer(List<Integer> answer) {
        this.answer = answer;
    }

    GuessResult guess(List<Integer> guessNumber) {
        int strike = 0;
        int ball = 0;
        for (int i = 0; i<answer.size(); i++) {
            if (answer.get(i).equals(guessNumber.get(i))) {
                strike += 1;
                continue;
            }

            if (answer.contains(guessNumber.get(i))) {
                ball += 1;
            }
        }

        return new GuessResult(strike, ball);
    }
}
