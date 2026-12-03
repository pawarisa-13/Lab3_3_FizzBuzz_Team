import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {
    
    private static final int MAX = 100;

    public String convert(int n) {
        if (n % 15 == 0) return "FizzBuzz";
        return String.valueOf(n);
    }

    public List<String> generate() {
        List<String> results = new ArrayList<>();
        for (int i = 1; i <= MAX; i++) {
            results.add(convert(i));
        }
        return results;
    }

    public static void main(String[] args) {
        for (String s : new FizzBuzz().generate()) {
            System.out.println(s);
        }
    }
}