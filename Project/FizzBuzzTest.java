import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class FizzBuzzTest {
    private final FizzBuzz fb = new FizzBuzz();

    @Test
    void normalNumber_returnsNumber() {
        assertEquals("1", fb.convert(1));
    }
}