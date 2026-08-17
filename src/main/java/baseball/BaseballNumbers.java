package baseball;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

class BaseballNumbers {
    static final int MIN = 1;
    static final int MAX = 9;
    static final int SIZE = 3;

    private final List<Integer> numbers;

    BaseballNumbers(List<Integer> numbers) {
        if (isDistinctNumbersWithValidSize(numbers)) {
            throw new IllegalArgumentException("중복 없는 숫자 3개가 필요합니다.");
        }

        this.numbers = numbers;
    }

    static BaseballNumbers random() {
        Set<Integer> numbersSet = new LinkedHashSet<>();
        do {
            numbersSet.add(Randoms.pickNumberInRange(MIN, MAX));
        } while(numbersSet.size() < 3);

        return new BaseballNumbers(new ArrayList<>(numbersSet));
    }

    private static boolean isDistinctNumbersWithValidSize(List<Integer> numbers) {
        return numbers.stream().distinct().count() != SIZE;
    }

}
