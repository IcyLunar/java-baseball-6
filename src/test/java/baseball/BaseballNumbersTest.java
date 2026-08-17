package baseball;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BaseballNumbersTest {
    @Test
    @DisplayName("올바른 compare 결과가 나오는지")
    void compare() {
        BaseballNumbers answer = new BaseballNumbers(List.of(1, 2, 3));

        assertEquals(
                "3스트라이크",
                answer.compare(new BaseballNumbers(List.of(1, 2, 3))).toString()
        );

        assertEquals(
                "2볼 1스트라이크",
                answer.compare(new BaseballNumbers(List.of(3, 2, 1))).toString()
        );

        assertEquals(
                "낫싱",
                answer.compare(new BaseballNumbers(List.of(4, 5, 6))).toString()
        );

        assertEquals(
                "3볼",
                answer.compare(new BaseballNumbers(List.of(3, 1, 2))).toString()
        );

        assertEquals(
                "1볼",
                answer.compare(new BaseballNumbers(List.of(9, 7, 1))).toString()
        );

        assertEquals(
                "2스트라이크",
                answer.compare(new BaseballNumbers(List.of(4, 2, 3))).toString()
        );
    }

    @Test
    @DisplayName("중복 있는 숫자들로 생성")
    void createWithDuplicatedNumbers() {
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 1, 2))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(3, 3, 3))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(9, 3, 9))
        );
    }

    @Test
    @DisplayName("올바르지 않은 범위의 숫자들로 생성")
    void createWithInvalidRangeNumbers() {
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 2, 10))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 2, 0))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 5, -9))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 5, 99))
        );
    }

    @Test
    @DisplayName("올바르지 않은 숫자개수로 생성")
    void createWithInvalidSizeOfNumbers() {
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 2, 3, 3))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 2, 3, 4))
        );
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(List.of(1, 2))
        );
    }

    @Test
    @DisplayName("null로 생성 시도 ")
    void createWithNull() {
        assertThrowsExactly(
                NullPointerException.class,
                () -> new BaseballNumbers(null)
        );
    }

    @Test
    @DisplayName("요소에 null을 넣고 생성")
    void createWithNullElement() {
        assertThrowsExactly(
                IllegalArgumentException.class,
                () -> new BaseballNumbers(Arrays.asList(1, 2, null))
        );
    }
}