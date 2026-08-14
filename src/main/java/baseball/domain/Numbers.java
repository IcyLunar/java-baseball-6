package baseball.domain;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
	public static final int SIZE = 3;	// 입력받을 수의 길이
	public static final int MIN = 1;	// 각 자릿수의 최소 값
	public static final int MAX = 9;	// 각 자릿수의 최대 값
	
	private final List<Integer> digits;
	
	public Numbers(List<Integer> digits) {
		validate(digits);
		this.digits = new ArrayList<>(digits);
	}
	
	// digits가 유효한 수인지 검증합니다.
	private void validate(List<Integer> digits) {
		validateSize(digits);
		validateRange(digits);
		validateDistinct(digits);
	}
	// 수의 크기 검사
	private void validateSize(List<Integer> digits) {
		if(digits.size() != SIZE) {
			throw new IllegalArgumentException(SIZE + "자리의 수만 입력 가능합니다.");
		}
	}
	// 각 자릿수의 범위 검사
	private void validateRange(List<Integer> digits) {
		for(int digit : digits) {
			if(digit < MIN || digit > MAX) {
				throw new IllegalArgumentException("각 자리의 수는 " + MIN + "~" + MAX + "까지의 수만 입력 가능합니다.");
			}
		}
	}
	// 각 자릿수의 중복여부 검사
	private void validateDistinct(List<Integer> digits) {
		if(digits.stream().distinct().count() != digits.size()) {
			throw new IllegalArgumentException("중복 되는 수는 입력이 불가합니다.");
		}
	}
	// 정답 숫자와 사용자가 입력한 숫자를 비교하여 결과를 반환한다.
	public Result compare(Numbers ans) {
		int strike = 0;
		int ball = 0;
		for(int i=0;i<SIZE;++i) {
			int digit = ans.digits.get(i);
			if(digits.get(i).equals(digit)) {
				strike++;
			} else if(digits.contains(digit)) {
				ball++;
			}
		}
		return new Result(strike, ball);
	}
}
