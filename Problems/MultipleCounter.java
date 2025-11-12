
import java.util.HashMap;
import java.util.Map;

public class MultipleCounter {
    
    public static void main(String args[]) {
        int[] numbers = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};
        Map<Integer, Integer> result = new HashMap<>();
        
        for (int divisor = 1; divisor <= 9; divisor++) {
            int count = 0;
            for (int number : numbers) {
                if (number % divisor == 0) {
                    count++;
                }
            }
            result.put(divisor, count);
        }
        
        System.out.println(result);
    }
}