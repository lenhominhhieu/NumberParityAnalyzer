import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PathCoverageTest {

    @Test
    void emptyArraySkipsLoop() {
        assertEquals(0, NumberParityAnalyzer.countEven(new int[]{}));
    }

    @Test
    void evenNumberTakesTrueBranch() {
        assertEquals(1, NumberParityAnalyzer.countEven(new int[]{2}));
    }

    @Test
    void oddNumberTakesFalseBranch() {
        assertEquals(0, NumberParityAnalyzer.countEven(new int[]{3}));
    }
}
