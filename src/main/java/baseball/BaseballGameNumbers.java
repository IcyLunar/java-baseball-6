package baseball;

import java.util.*;
import java.util.stream.Collectors;

public class BaseballGameNumbers {
    public final static int NUMBER_SIZE = 3;

    private final int[] numbers;

    public BaseballGameNumbers(int[] numbers) {
        Objects.requireNonNull(numbers, "numbers는 null일 수 없습니다");
        validateLength(numbers);
        validateUnique(numbers);
        this.numbers = Arrays.copyOf(numbers, NUMBER_SIZE);
    }

    public int get(int index) {
        return numbers[index];
    }

    private static void validateLength(int[] numbers) {
        if (numbers.length == NUMBER_SIZE) return;
        throw new IllegalArgumentException("numbers 길이는 3이어야 합니다.");
    }

    private static void validateUnique(int[] numbers) {
        Set<Integer> set = Arrays.stream(numbers).boxed().collect(Collectors.toSet());
        if (set.size() != NUMBER_SIZE) {
            throw new IllegalArgumentException("numbers는 unique 해야 합니다.");
        }
    }

    public static BaseballGameNumbers parse(String string) {
        Objects.requireNonNull(string, "string은 null이 될 수 없습니다.");
        validateLengthForParse(string);

        // 이것도 분리를 해야할까?
        // 검증 후 실 로직
        int[] temp = new int[NUMBER_SIZE];
        for (int i=0; i<NUMBER_SIZE; i++) {
            char ch = string.charAt(i);
            if (!Character.isDigit(ch)) {
                throw new IllegalArgumentException("올바른 형식의 string을 입력해주세요.");
            }
            temp[i] = ch - '0';
        }

        return new BaseballGameNumbers(temp);
    }

    private static void validateLengthForParse(String string) {
        if (string.length() == NUMBER_SIZE) return;
        throw new IllegalArgumentException("올바른 형식의 string을 입력해주세요: " + string);
    }
}
