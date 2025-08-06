import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    @ParameterizedTest
    @CsvSource({
        "1, 2, 3",
        "5, 3, 8",
        "-1, -2, -3",
        "0, 0, 0",
        "-5, 10, 5",
        "1000, 2000, 3000"
    })
    public void testAddParameterized(int a, int b, int expected) {
        Calculator calculator = new Calculator();
        int result = calculator.add(a, b);
        assertEquals(expected, result, "Failed for input: " + a + ", " + b);
    }

    @Test
    public void testAddWithRandomValues() {
        Calculator calculator = new Calculator();
        Random rand = new Random();
        for (int i = 0; i < 100; i++) {
            int a = rand.nextInt(1000) - 500;
            int b = rand.nextInt(1000) - 500;
            assertEquals(a + b, calculator.add(a, b), "Failed for a=" + a + ", b=" + b);
        }
    }
}
