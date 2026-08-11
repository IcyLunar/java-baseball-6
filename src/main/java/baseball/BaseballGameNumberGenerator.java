package baseball;

import camp.nextstep.edu.missionutils.Randoms;

public class BaseballGameNumberGenerator implements NumberGenerator{
    @Override
    public int generate() {
        return Randoms.pickNumberInRange(1, 9);
    }
}
