public class FibonacciNumber {

    public static int fibonacci(int n) {

        if (n <= 1) {
            return n;
        }

        int prev2 = 0;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {
            int current = prev1 + prev2;

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int n = 7;

        System.out.println("Fibonacci number at position " + n + ": " + fibonacci(n));
    }
}