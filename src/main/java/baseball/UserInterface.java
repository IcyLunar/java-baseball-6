package baseball;

import camp.nextstep.edu.missionutils.Console;

public class UserInterface {
    public void run() {
        while (true) {
            System.out.println("숫자 야구 게임을 시작합니다.");

            // 야구 게임 시작
            Game game = new Game();
            gameStart(game);

            System.out.print("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
            String input = Console.readLine();

            if (input.equals("1")) {
                continue;
            }

            if (input.equals("2")) {
                System.out.println("프로그램을 종료합니다.");
                break;
            }

            throw new IllegalArgumentException();

        }
    }

    private void gameStart(Game game) {
        while (true) {
            System.out.print("숫자를 입력해주세요 : ");
            String s = Console.readLine();

            int[] result = game.getResult(s);
            printWithGameResult(result);
            if (result[1] == 3) {
                System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 종료");
                break;
            }
        }
    }

    private void printWithGameResult(int[] result) {
        if (result[0] == 0 && result[1] == 0) {
            System.out.println("낫싱");
            return;
        }

        StringBuilder stringBuilder = new StringBuilder();
        if (result[0] > 0) {
            stringBuilder.append(result[0]).append("볼");
        }
        if (result[1] > 0) {
            stringBuilder.append(" ").append(result[1]).append("스트라이크");
        }
        System.out.println(stringBuilder);
    }
}
