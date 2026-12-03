import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;

class FizzBuzzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void normalNumber_returnsNumber() {
        assertEquals("1", fb.convert(1));
    }

    @Test
    void multipleOfThree_returnsFizz() {
        assertEquals("Fizz", fb.convert(3));
        assertEquals("Fizz", fb.convert(6));
        assertEquals("Fizz", fb.convert(9));
    }
    @Test
    void multipleOf5_returnsBuzz() {
        assertEquals("Buzz", fb.convert(5));
        assertEquals("Buzz", fb.convert(10));
    }
   
    @ParameterizedTest
    @ValueSource(ints = {15, 30, 45, 60, 75, 90})
    void multiplesOf15_returnFizzBuzz(int n) {
        assertEquals("FizzBuzz", fb.convert(n));
    }

    @Test
    void generate_returns100Results() {
        List<String> results = fb.generate();
        assertEquals(100, results.size());
        assertEquals("1", results.get(0));
        assertEquals("FizzBuzz", results.get(14));
    }
}
