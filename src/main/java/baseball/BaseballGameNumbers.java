package baseball;

import java.util.Arrays;

public class BaseballGameNumbers {
    public final static int NUMBER_SIZE = 3;

    private final int[] numbers;

    public BaseballGameNumbers(int[] numbers) {
        if (numbers==null || numbers.length < NUMBER_SIZE) {
            throw new IllegalArgumentException("올바른 numbers 배열을 입력해주세요.");
        }

        this.numbers = Arrays.copyOf(numbers, NUMBER_SIZE);
    }

    // 이게 여기있어도 되는가
    public BaseballGameNumbers(NumberGenerator numberGenerator) {
        this.numbers = new int[NUMBER_SIZE];

        int i = 0;
        while (i < NUMBER_SIZE) {
            int generatedNumber = numberGenerator.generate();

            boolean exist = Arrays.stream(numbers).anyMatch(number -> number == generatedNumber);
            if (exist) {
                continue;
            }
            this.numbers[i++] = generatedNumber;
        }
    }

    public int get(int index) {
        return numbers[index];
    }

    public static BaseballGameNumbers parse(String string) {
        if (string == null || string.length() < NUMBER_SIZE) {
            throw new IllegalArgumentException("올바른 string을 입력해주세요.");
        }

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
}
