package baseball.util;

import java.util.ArrayList;
import java.util.List;

import baseball.domain.Numbers;
import camp.nextstep.edu.missionutils.Randoms;

public class NumbersGenerator {
	public static Numbers generate() {
		List<Integer> digits = new ArrayList<>();
		while (digits.size() < Numbers.SIZE) {
			addUniqueNumber(digits);
		}
		return new Numbers(digits);
	}
	// 중복되지 않는 임의의 수 하나를 추가한다.
	private static void addUniqueNumber(List<Integer> digits) {
		int number = Randoms.pickNumberInRange(Numbers.MIN, Numbers.MAX);
		if (!digits.contains(number)) {
			digits.add(number);
		}
	}
}
