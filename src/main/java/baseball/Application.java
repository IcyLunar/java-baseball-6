package baseball;

public class Application {
    public static void main(String[] args) {
        UserInterface cli = new CommandUserInterface();
        Game baseballGame = new BaseballGame();

        cli.print("숫자 야구 게임을 시작합니다.");
        while (!baseballGame.isGameEnd()) {
            cli.print("숫자를 입력해주세요 : ");
            String input = cli.input();
            String result = baseballGame.interaction(input);
            cli.print(result);
        }
        cli.print("3개의 숫자를 모두 맞히셨습니다! 게임 종료");
    }
}
