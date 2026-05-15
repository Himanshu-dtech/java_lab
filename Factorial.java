import java.util.Scanner;

public class Factorial {
    // Maximum index for which factorial fits in a long
    private static final int MAX = 20;
    // Array to hold pre‑computed factorials (optional, but as per the problem)
    private static long[] factorialCache = new long[MAX + 1];

    public static long factorial(int x) {
        if (x < 0) {
            throw new IllegalArgumentException("value of x must be positive");
        }
        if (x > MAX) {
            throw new IllegalArgumentException("result will overflow");
        }

        // Compute factorial and store in cache if needed
        long result = 1;
        for (int i = 1; i <= x; i++) {
            result *= i;
        }
        factorialCache[x] = result;   // store the result
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (0 to 20): ");
        int num = sc.nextInt();

        try {
            long fact = factorial(num);
            System.out.println(num + "! = " + fact);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}