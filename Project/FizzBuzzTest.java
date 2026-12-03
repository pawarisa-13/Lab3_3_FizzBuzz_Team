import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FizzBuzzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void normalNumber_returnsNumber() {
        assertEquals("1", fb.convert(1));
    }

    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 60, 75, 90})
    void multiplesOf15_returnFizzBuzz(int n) {
        assertEquals("FizzBuzz", fb.convert(n));
    }
    
}