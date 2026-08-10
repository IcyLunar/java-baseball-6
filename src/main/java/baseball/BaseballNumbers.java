package baseball;

import java.util.Arrays;

public class BaseballNumbers {
    private final int[] numbers;
    public static final int SIZE = 3;

    public BaseballNumbers(int[] numbers) {
        validateNumbers(numbers);

        this.numbers = numbers.clone();
    }

    private static void validateNumbers(int[] numbers) {
        // null check
        if (numbers == null) {
            throw new IllegalArgumentException("int[] 배열을 입력하세요.");
        }

        // 숫자가 3개인지 검증
        if (numbers.length != SIZE) {
            throw new IllegalArgumentException(
                    String.format("크기가 3인 int[] 배열을 입력하세요. 현재: %s", numbers.length)
            );
        }

        // 각 숫자가 1~9 사이인지 검증
        for (int number : numbers) {
            if (number < 1 || 9 < number) {
                throw new IllegalArgumentException(
                        String.format("1부터 9까지의 숫자로 이루어진 int[] 배열을 입력하세요. 현재: %s", Arrays.toString(numbers))
                );
            }
        }

        // 중복된 숫자가 있는지 검증
        if (numbers[0] == numbers[1] || numbers[1] == numbers[2] || numbers[2] == numbers[0]) {
            throw new IllegalArgumentException("중복된 숫자가 존재하면 안됩니다.");
        }
    }

    public static BaseballNumbers parse(String string) {
        // null check
        if (string == null) {
            throw new IllegalArgumentException("문자열을 입력하세요.");
        }

        if (string.length() != SIZE) {
            throw new IllegalArgumentException("올바른 형식의 문자열을 입력하세요.");
        }

        int[] parsedNumbers = new int[SIZE];
        for (int i = 0; i < SIZE; i++) {
            char ch = string.charAt(i);

            if (!Character.isDigit(ch)) {
                throw new IllegalArgumentException("올바른 형식의 문자열을 입력하세요.");
            }
            parsedNumbers[i] = ch - '0';
        }

        return new BaseballNumbers(parsedNumbers);
    }

    public int get(int index) {
        return numbers[index];
    }
}
