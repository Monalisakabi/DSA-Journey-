public class NumbersWithRepeatedDigits {

    public static int numDupDigitsAtMostN(int n) {

        return n - countUniqueDigits(n);
    }

    private static int countUniqueDigits(int n) {

        String s = String.valueOf(n);
        int len = s.length();

        int count = 0;

        // Count numbers having fewer digits
        for (int i = 1; i < len; i++) {
            count += 9 * permutation(9, i - 1);
        }

        boolean[] used = new boolean[10];

        // Count numbers having the same number of digits
        for (int i = 0; i < len; i++) {

            int currentDigit = s.charAt(i) - '0';
            int start = (i == 0) ? 1 : 0;

            for (int d = start; d < currentDigit; d++) {

                if (!used[d]) {
                    count += permutation(
                        9 - i,
                        len - i - 1
                    );
                }
            }

            if (used[currentDigit]) {
                return count;
            }

            used[currentDigit] = true;
        }

        return count + 1;
    }

    private static int permutation(int available, int length) {

        int result = 1;

        for (int i = 0; i < length; i++) {
            result *= available - i;
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 100;

        System.out.println(numDupDigitsAtMostN(n));
    }
}