package baseball;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

class BaseballNumbers {
    static final int MIN = 1;
    static final int MAX = 9;
    static final int SIZE = 3;

    private final List<Integer> numbers;

    BaseballNumbers(List<Integer> numbers) {
        Objects.requireNonNull(numbers, "number는 null일 수 없습니다.");

        validateNumbers(numbers);
        this.numbers = List.copyOf(numbers);
    }

    BaseballCompareResult compare(BaseballNumbers guessNumber) {
        int strike = 0;
        int ball = 0;
        for (int i = 0; i < SIZE; i++) {
            if (this.numbers.get(i).equals(guessNumber.numbers.get(i))) {
                strike += 1;
                continue;
            }

            if (this.numbers.contains(guessNumber.numbers.get(i))) {
                ball += 1;
            }
        }

        return new BaseballCompareResult(strike, ball);
    }

    static BaseballNumbers random() {
        Set<Integer> numbersSet = new LinkedHashSet<>();
        do {
            numbersSet.add(Randoms.pickNumberInRange(MIN, MAX));
        } while (numbersSet.size() < SIZE);

        return new BaseballNumbers(new ArrayList<>(numbersSet));
    }


    private void validateNumbers(List<Integer> numbers) {
        validateNotNullElement(numbers);
        validateSizeOfNumbers(numbers);
        validateDistinctNumbers(numbers);
        validateInBound(numbers);
    }

    private void validateNotNullElement(List<Integer> numbers) {
        if (numbers.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("요소는 null일 수 없습니다.");
        }
    }

    private void validateSizeOfNumbers(List<Integer> numbers) {
        if (numbers.size() != SIZE) {
            throw new IllegalArgumentException("3개의 숫자가 필요합니다.");
        }
    }

    private static void validateDistinctNumbers(List<Integer>numbers) {
        if (numbers.stream().distinct().count() != numbers.size()) {
            throw new IllegalArgumentException("중복 없는 숫자가 필요합니다.");
        }
    }

    private static void validateInBound(List<Integer>numbers) {
        if (numbers.stream().anyMatch(number -> number < MIN || number > MAX)) {
            throw new IllegalArgumentException(
                    String.format("숫자의 범위는 %d ~ %d 입니다.", MIN, MAX)
            );
        }
    }
}
