package baseball;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class RandomBaseballGameNumbersGenerator {
    public static BaseballGameNumbers generate() {
        // 삽입순서를 유지하기 위해 LinkedHashSet 사용
        // 어차피 랜덤 생성이기에 일반 HashSet으로 바꾸는 것도 고려해볼 것.
        Set<Integer> set = new LinkedHashSet<>();
        while (set.size() < BaseballGameNumbers.NUMBER_SIZE) {
            int newNumber = Randoms.pickNumberInRange(1, 9);
            set.add(newNumber);
        }
        int[] ints = set2intArray(set);
        return new BaseballGameNumbers(ints);
    }

    private static int[] set2intArray(Set<Integer> set) {
        int[] result = new int[set.size()];
        int i = 0;
        for (Integer integer : set) {
            result[i++] = integer;
        }
        return result;
    }
}
