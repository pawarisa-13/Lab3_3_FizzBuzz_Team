public class FizzBuzz {
    public String convert(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        return String.valueOf(n);
    }
}