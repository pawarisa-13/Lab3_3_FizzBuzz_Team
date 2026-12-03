public class FizzBuzz {
    public String convert(int n) {
        if (n % 3 == 0) {
            return "Fizz";
        }
        return String.valueOf(n);
    }
    
    private boolean isFizz(int n) {
        return n % 3 == 0;
    }
}