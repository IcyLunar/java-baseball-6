package baseball;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BaseballGameTest {
    @Test
    @DisplayName("isGameEnd 테스트 (true)")
    void testIsGameEndMethod1() {
        BaseballGame game = new BaseballGame(new BaseballNumbers(List.of(1, 2, 3)));
        game.judge(new BaseballNumbers(List.of(1, 2, 3)));
        assertTrue(game.isGameEnd());
    }

    @Test
    @DisplayName("isGameEnd 테스트 (false)")
    void testIsGameEndMethod2() {
        BaseballGame game = new BaseballGame(new BaseballNumbers(List.of(1, 2, 3)));
        game.judge(new BaseballNumbers(List.of(1, 2, 4)));
        assertFalse(game.isGameEnd());

        game.judge(new BaseballNumbers(List.of(5, 6, 7)));
        assertFalse(game.isGameEnd());

        game.judge(new BaseballNumbers(List.of(3, 2, 1)));
        assertFalse(game.isGameEnd());
    }
}