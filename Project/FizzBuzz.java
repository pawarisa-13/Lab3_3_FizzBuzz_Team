public class FizzBuzz {
    public String convert(int n) {
        if (isFizz(n)) {
            return "Fizz";
        }
        if (n % 5 == 0) return "Buzz";
        return String.valueOf(n);
    }
    
    private boolean isFizz(int n) {
        return n % 3 == 0;
    }
}