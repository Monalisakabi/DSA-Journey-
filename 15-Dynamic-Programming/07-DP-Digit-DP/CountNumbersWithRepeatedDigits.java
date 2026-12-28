public class CountNumbersWithRepeatedDigits {

    public static int countNumbersWithRepeatedDigits(int n) {

        String number = String.valueOf(n);
        int uniqueCount = countUniqueNumbers(number);

        return n - uniqueCount;
    }

    private static int countUniqueNumbers(String number) {

        int length = number.length();
        int count = 0;

        for (int i = 1; i < length; i++) {
            count += 9 * permutation(9, i - 1);
        }

        boolean[] used = new boolean[10];

        for (int i = 0; i < length; i++) {

            int currentDigit = number.charAt(i) - '0';

            for (int digit = (i == 0 ? 1 : 0);
                 digit < currentDigit; digit++) {

                if (!used[digit]) {
                    count += permutation(9 - i, length - i - 1);
                }
            }

            if (used[currentDigit]) {
                return count;
            }

            used[currentDigit] = true;
        }

        return count + 1;
    }

    private static int permutation(int m, int k) {

        int result = 1;

        for (int i = 0; i < k; i++) {
            result *= (m - i);
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 20;

        System.out.println("Input: " + n);
        System.out.println(
            "Numbers with repeated digits: "
            + countNumbersWithRepeatedDigits(n)
        );
    }
}