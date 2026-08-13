package baseball;

import controller.BaseballController;
import view.InputView;
import view.OutputView;

public class Application {
    public static void main(String[] args) {
        BaseballController baseballController = new BaseballController(new InputView(), new OutputView());
        baseballController.startGame();
    }
}
