package baseball;

import camp.nextstep.edu.missionutils.Randoms;

public class Game {
    BaseballNumbers baseballNumbers;

    private enum Status {
        STRIKE,
        BALL,
        NONE
    }

    public Game() {
        int[] randomNumbers = generateRandomNumbers();
        baseballNumbers = new BaseballNumbers(randomNumbers);
    }

    /**
     *
     * @param string
     * @return int[0]: ball의 개수 , int[1]: strike의 개수
     */
    public int[] getResult(String string) {
        BaseballNumbers parsedNumbers = BaseballNumbers.parse(string);

        int strikeCount = 0;
        int ballCount = 0;
        for (int i=0; i<BaseballNumbers.SIZE; i++) {
            Status status = getStatus(parsedNumbers.get(i), i);
            if (status == Status.STRIKE) strikeCount++;
            else if (status == Status.BALL) ballCount++;
        }

        return new int[]{ballCount, strikeCount};
    }

    private Status getStatus(int number, int index) {
        for (int i=0; i<BaseballNumbers.SIZE; i++) {
            if (baseballNumbers.get(i) != number) {
                continue;
            }

            if (i != index) {
                return Status.BALL;
            }
            return Status.STRIKE;
        }
        return Status.NONE;
    }



    // 숫자 야구 게임을 위한 랜덤 숫자 3개를 생성하여 반환합나디. (중복 없음)
    private static int[] generateRandomNumbers() {
        int[] randomNumbers = new int[3];
        int i=0;
        while (i < 3) {
            int number = Randoms.pickNumberInRange(1, 9);
            boolean isDuplicated = false;
            for (int k=0; k<i; k++) {
                if (number == randomNumbers[k]) {
                    isDuplicated = true;
                    break;
                }
            }

            if (isDuplicated) {
                continue;
            }
            randomNumbers[i++] = number;
        }
        return randomNumbers;
    }
}
