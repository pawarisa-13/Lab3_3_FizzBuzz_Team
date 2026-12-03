import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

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
}   
