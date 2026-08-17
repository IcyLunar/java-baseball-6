package baseball.view;

import java.util.ArrayList;
import java.util.List;

import baseball.domain.Command;
import baseball.domain.Numbers;
import camp.nextstep.edu.missionutils.Console;

public class InputView {
	// 수를 입력받아 Numbers 형태로 반환한다.
	public Numbers readNumber() {
		String input = Console.readLine();
		return new Numbers(toDigits(input));
	}
	// 명령을 입력받아 반환한다.
	public Command readCommand() {
		String input = Console.readLine();
		return Command.from(input);
	}
	// 입력받은 String을 List<Integer>로 변환하여 반환한다.
	private List<Integer> toDigits(String input) {
		List<Integer> digits = new ArrayList<>();
		for(char c: input.toCharArray()) {
			digits.add(toDigit(c));
		}
		return digits;
	}
	// 문자 하나를 숫자로 변환한다.
	private int toDigit(char c) {
		if(!Character.isDigit(c)) {
			throw new IllegalArgumentException("숫자만 입력 가능합니다.");
		}
		return Character.getNumericValue(c);
	}
}
