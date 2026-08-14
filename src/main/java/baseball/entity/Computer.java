package baseball.entity;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;

public class Computer {
	 
	private final Numbers ans;
	
	public Computer(Numbers numbers) {
		this.ans = numbers;
	}
	// 정답 숫자를 생성한다.
	public static Computer initiate() {
		List<Integer> digits = new ArrayList<>();
		while (digits.size() < Numbers.SIZE) {
		    int randomNumber = Randoms.pickNumberInRange(Numbers.MIN, Numbers.MAX);
		    if (!digits.contains(randomNumber)) {
		        digits.add(randomNumber);
		    }
		}
		return new Computer(new Numbers(digits));
	}
	// 사용자가 입력한 숫자와 정답 숫자를 비교하여 결과를 반환한다.
	public Result judge(Numbers player) {
		return player.compare(ans);
	}
}
