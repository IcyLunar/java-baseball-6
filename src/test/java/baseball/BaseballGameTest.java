package baseball;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BaseballGameTest {
    @Test
    @DisplayName("올바른 guess 결과가 나오는지")
    void guessTest() {
        BaseballGame computer = new BaseballGame(List.of(1, 2, 3));
        assertEquals(
                "3스트라이크",
                computer.guess(List.of(1, 2, 3)).toString()
        );

        assertEquals(
                "2볼 1스트라이크",
                computer.guess(List.of(3, 2, 1)).toString()
        );

        assertEquals(
                "낫싱",
                computer.guess(List.of(4, 5, 6)).toString()
        );

        assertEquals(
                "3볼",
                computer.guess(List.of(3, 1, 2)).toString()
        );

        assertEquals(
                "1볼",
                computer.guess(List.of(9, 7, 1)).toString()
        );

        assertEquals(
                "2스트라이크",
                computer.guess(List.of(4, 2, 3)).toString()
        );
    }
}