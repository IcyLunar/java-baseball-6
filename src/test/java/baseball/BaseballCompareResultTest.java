package baseball;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaseballCompareResultTest {
    @Test
    @DisplayName("isGameEndResult 반환값")
    void testIsGameEndResultMethod() {
        assertTrue(new BaseballCompareResult(3, 0).isGameEndResult());
        assertFalse(new BaseballCompareResult(2, 0).isGameEndResult());
        assertFalse(new BaseballCompareResult(1, 3).isGameEndResult());
    }
}