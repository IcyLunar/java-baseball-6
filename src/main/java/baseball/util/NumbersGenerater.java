package baseball.util;

import java.util.ArrayList;
import java.util.List;

import baseball.entity.Numbers;
import camp.nextstep.edu.missionutils.Randoms;

public class NumbersGenerater {
	public static Numbers generate() {
		List<Integer> digits = new ArrayList<>();
		while (digits.size() < Numbers.SIZE) {
		    int randomNumber = Randoms.pickNumberInRange(Numbers.MIN, Numbers.MAX);
		    if (!digits.contains(randomNumber)) {
		        digits.add(randomNumber);
		    }
		}
		return new Numbers(digits);
	}
}
