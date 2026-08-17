package baseball;

import camp.nextstep.edu.missionutils.Console;

class BaseballGameController {
    private static final String GAME_CONTINUE_OPTION = "1";
    private static final String GAME_EXIT_OPTION = "2";

    void run() {
        System.out.println("숫자 야구 게임을 시작합니다.");
        do {
            startNewGame();
        } while (askToContinueGame());
    }

    private boolean askToContinueGame() {
        System.out.printf(
                "게임을 새로 시작하려면 %s, 종료하려면 %s를 입력하세요.%n",
                GAME_CONTINUE_OPTION, GAME_EXIT_OPTION);
        String input = Console.readLine();
        if (input.equals(GAME_CONTINUE_OPTION)) {
            return true;
        }
        if (input.equals(GAME_EXIT_OPTION)) {
            return false;
        }
        throw new IllegalArgumentException(
                String.format("잘못된 입력입니다. 현재 입력: %s", input)
        );
    }

    private void startNewGame() {
        BaseballGame game = new BaseballGame(BaseballNumbers.random());

        do {
            loopLogic(game);
        } while (!game.isGameEnd());
        System.out.printf("%d개의 숫자를 모두 맞히셨습니다! 게임 종료%n", BaseballNumbers.SIZE);
    }

    private void loopLogic(BaseballGame game) {
        System.out.print("숫자를 입력해주세요 : ");
        String input = Console.readLine();

        BaseballNumbers guess = BaseballNumbers.parse(input);
        BaseballCompareResult judge = game.judge(guess);
        System.out.println(judge);
    }
}
