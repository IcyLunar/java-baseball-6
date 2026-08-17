package baseball;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;
import java.util.stream.IntStream;

class BaseballNumbers {
    private static final char MIN_ASCII = '1';
    private static final char MAX_ASCII = '9';
    private static final char ZERO_ASCII = '0';

    static final int MIN = MIN_ASCII - ZERO_ASCII;
    static final int MAX = MAX_ASCII - ZERO_ASCII;
    static final int SIZE = 3;

    private final List<Integer> numbers;

    BaseballNumbers(List<Integer> numbers) {
        Objects.requireNonNull(numbers, "number는 null일 수 없습니다.");

        validateNumbers(numbers);
        this.numbers = List.copyOf(numbers);
    }

    BaseballCompareResult compare(BaseballNumbers guessNumber) {
        int strike = countStrikes(guessNumber);
        int matchedNumbers = countMatchedNumbers(guessNumber);
        int ball = matchedNumbers - strike;

        return new BaseballCompareResult(strike, ball);
    }

    static BaseballNumbers random() {
        Set<Integer> numbersSet = new LinkedHashSet<>();
        do {
            numbersSet.add(Randoms.pickNumberInRange(MIN, MAX));
        } while (numbersSet.size() < SIZE);

        return new BaseballNumbers(new ArrayList<>(numbersSet));
    }

    static BaseballNumbers parse(String string) {
        Objects.requireNonNull(string);

        validateLength(string);
        validateEachCharacter(string);

        List<Integer> parsedList = string.chars().mapToObj((chr) -> chr - ZERO_ASCII).toList();
        return new BaseballNumbers(parsedList);
    }

    private static void validateEachCharacter(String string) {
        if (string.chars().anyMatch((chr) -> chr < MIN_ASCII || chr > MAX_ASCII)) {
            throw new IllegalArgumentException(
                    String.format("각 문자는 %d~%d사이의 숫자를 나타내는 문자여야 합니다.", MIN, MAX)
            );
        }
    }

    private static void validateLength(String string) {
        if (string.length() != SIZE) {
            throw new IllegalArgumentException(
                    String.format("파싱된 문자열의 길이는 %d이어야합니다. 현재: %d", SIZE, string.length())
            );
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BaseballNumbers that = (BaseballNumbers) o;
        return Objects.equals(numbers, that.numbers);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numbers);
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

    private int countMatchedNumbers(BaseballNumbers guessNumber) {
        return (int) numbers.stream()
                .filter(guessNumber.numbers::contains)
                .count();
    }

    private int countStrikes(BaseballNumbers guessNumber) {
        return (int) IntStream.range(0, SIZE)
                .filter(i -> numbers.get(i).equals(guessNumber.numbers.get(i)))
                .count();
    }
}
