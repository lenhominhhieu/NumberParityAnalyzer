import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StatementCoverageTest {

    @Test
    void countsEvenNumbersInMixedArray() {
        int[] numbers = {1, 2, 3, 4};

        int result = NumberParityAnalyzer.countEven(numbers);

        assertEquals(2, result);
    }
}
