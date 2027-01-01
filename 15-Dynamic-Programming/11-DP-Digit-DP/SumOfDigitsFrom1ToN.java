public class SumOfDigitsFrom1ToN {

    public static long sumOfDigits(long n) {

        long total = 0;

        for (long factor = 1; factor <= n; factor *= 10) {

            long lower = n % factor;
            long current = (n / factor) % 10;
            long higher = n / (factor * 10);

            // Contribution of complete digit cycles
            total += higher * 45 * factor;

            // Contribution of smaller digits
            total += current * (current - 1) / 2 * factor;

            // Contribution of the current digit
            total += current * (lower + 1);

            if (factor > n / 10) {
                break;
            }
        }

        return total;
    }

    public static void main(String[] args) {

        long n = 12;

        System.out.println(sumOfDigits(n));
    }
}