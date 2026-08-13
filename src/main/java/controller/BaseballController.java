package controller;

import entity.Computer;
import entity.Numbers;
import entity.Result;
import view.InputView;
import view.OutputView;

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
