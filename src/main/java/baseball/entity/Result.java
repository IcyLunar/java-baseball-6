package baseball.entity;

public class Result {
	
	private final int strike;
	private final int ball;
	
	public Result(int strike, int ball) {
		this.strike = strike;
		this.ball = ball;
	}
	// Strike가 3개임을 검증한다.
	public boolean isAllStrike() {
		return strike == Numbers.SIZE;
	}
	// 결과 메시지를 생성하여 반환한다.
	public String message() {
		// 일치하는 숫자가 존재하지 않음
		if(strike == 0 && ball == 0) {
			return "낫싱";
		}
		// 이외의 경우
		StringBuilder builder = new StringBuilder();
		if(ball > 0) {
			builder.append(ball).append("볼 ");
		}
		if(strike > 0) {
			builder.append(strike).append("스트라이크");
		}
		return builder.toString();
	}

}
