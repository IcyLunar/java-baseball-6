package baseball.controller;

import baseball.entity.Computer;
import baseball.entity.Numbers;
import baseball.entity.Result;
import baseball.view.InputView;
import baseball.view.OutputView;

public class BaseballController {
	
	private final InputView inputView;
	private final OutputView outputView;
	
	public BaseballController(InputView inputView, OutputView outputView) {
		this.inputView = inputView;
		this.outputView = outputView;
	}
	// 게임을 시작한다.
	public void startGame() {
		outputView.printStartGame();
		do {
			startRound();
			outputView.printRestartGame();
		} while(inputView.readCommand().isRestart());
	}
	// 라운드를 시작한다.
	private void startRound() {
		Computer computer = Computer.initiate();
		Result result;
		do {
			outputView.printInputNumber();
			Numbers player = inputView.readNumber();
			result = computer.judge(player);
			outputView.printMatchResult(result);
		} while(!result.isAllStrike());
		outputView.printEndGame();
	}
}
