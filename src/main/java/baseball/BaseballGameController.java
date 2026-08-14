package baseball;

public class BaseballGameController {
    private final UserInterface ui;

    public BaseballGameController(UserInterface userInterface) {
        this.ui = userInterface;
    }

    public void run() {
        ui.print("숫자 야구 게임을 시작합니다.");
        do {
            newGameStart();
        } while (restartByUserInput());
    }

    private void newGameStart() {
        BaseballGameNumbers answer = RandomBaseballGameNumbersGenerator.generate();
        BaseballGame baseballGame = new BaseballGame(answer);
        while (!baseballGame.isGameEnd()) {
            guessBaseballNumber(baseballGame);
        }
        ui.print("3개의 숫자를 모두 맞히셨습니다! 게임 종료");
    }

    private void guessBaseballNumber(BaseballGame baseballGame) {
        ui.print("숫자를 입력해주세요 : ");
        String input = ui.input();
        BaseballGameNumbers guessNumbers = BaseballGameNumbers.parse(input);
        BaseballGameResult gameResult = baseballGame.play(guessNumbers);
        ui.print(gameResult.generateResultMessage());
    }

    private boolean restartByUserInput() {
        ui.print("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
        String input = ui.input();
        if (input.equals("1")) {
            return true;
        }
        if (input.equals("2")) {
            return false;
        }
        throw new IllegalArgumentException("올바른 선택지를 입력하지 않았습니다.");
    }
}
