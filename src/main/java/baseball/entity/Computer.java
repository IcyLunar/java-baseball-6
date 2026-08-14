package baseball.entity;

import baseball.util.NumbersGenerater;

public class Computer {
	 
	private final Numbers ans;
	
	public Computer(Numbers numbers) {
		this.ans = numbers;
	}
	// 정답 숫자를 생성한다.
	public static Computer initiate() {
		return new Computer(NumbersGenerater.generate());
	}
	// 사용자가 입력한 숫자와 정답 숫자를 비교하여 결과를 반환한다.
	public Result judge(Numbers player) {
		return player.compare(ans);
	}
}
