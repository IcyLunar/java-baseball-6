package baseball.domain;

public enum Command {
	RESTART("1"),	// 재시작
	EXIT("2");		// 종료

	private final String value;
	
	Command(String value) {
		this.value = value;
	}
	// 입력된 String값을 검증하고 해당하는 Command를 반환한다.
	public static Command from(String input) {
		for(Command command : values()) {
			if(command.value.equals(input)) {
				return command;
			}
		}
		throw new IllegalArgumentException("1 또는 2만 입력할 수 있습니다.");
	}
	// Command가 RESTART인지 검증한다.
	public boolean isRestart() {
		return this == RESTART;
	}
}
