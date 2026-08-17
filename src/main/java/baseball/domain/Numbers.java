package baseball.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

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
		boolean hasOutOfRange = digits.stream().anyMatch(this::isOutOfRange);
		if(hasOutOfRange) {
			throw new IllegalArgumentException("각 자리의 수는 " + MIN + "~" + MAX + "까지의 수만 입력 가능합니다.");
		}
	}
	// 자릿수가 허용 범위를 벗어나는지 검사한다.
	private boolean isOutOfRange(int digit) {
		return digit < MIN || digit > MAX;
	}
	// 각 자릿수의 중복여부 검사
	private void validateDistinct(List<Integer> digits) {
		long distinctCount = digits.stream().distinct().count();
		if(distinctCount != digits.size()) {
			throw new IllegalArgumentException("중복 되는 수는 입력이 불가합니다.");
		}
	}
	// 정답 숫자와 사용자가 입력한 숫자를 비교하여 결과를 반환한다.
	public Result compare(Numbers answer) {
		return new Result(countStrike(answer), countBall(answer));
	}
	// 같은 자리, 같은 수의 개수를 센다.
	private int countStrike(Numbers answer) {
		return (int) IntStream.range(0, SIZE)
				.filter(position -> isStrike(answer, position))
				.count();
	}
	// 다른 자리에 존재하는 수의 개수를 센다.
	private int countBall(Numbers answer) {
		return (int) IntStream.range(0, SIZE)
				.filter(position -> isBall(answer, position))
				.count();
	}
	// 해당 자리가 스트라이크인지 검사한다.
	private boolean isStrike(Numbers answer, int position) {
		return digits.get(position).equals(answer.digits.get(position));
	}
	// 해당 자리가 볼인지 검사한다.
	private boolean isBall(Numbers answer, int position) {
		return !isStrike(answer, position) && digits.contains(answer.digits.get(position));
	}
}
