import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Solutions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the value of servings n:");
        int n = scanner.nextInt();
        Solutions solutions = new Solutions();
        System.out.println((solutions.soupServings(n)));
        scanner.close();
    }
    private Map<String, Double> memo = new HashMap<>();

    public double soupServings(int n) {
        if (n >= 5000) return 1.0;

        int scaledN = (n + 24) / 25;
        return dp(scaledN, scaledN);
    }

    private double dp(int a, int b) {
        if (a <= 0 && b <= 0) return 0.5;
        if (a <= 0) return 1.0;
        if (b <= 0) return 0.0;

        String key = a + "," + b;
        if (memo.containsKey(key)) return memo.get(key);

        double result = 0.25 * (
            dp(a - 4, b) +
            dp(a - 3, b - 1) +
            dp(a - 2, b - 2) +
            dp(a - 1, b - 3)
        );

        memo.put(key, result);
        return result;
    }
}
