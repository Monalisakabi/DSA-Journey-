public class CountDigitOccurrences {

    public static int countDigitOccurrences(int n, int digit) {

        int count = 0;

        for (int i = 0; i <= n; i++) {

            int number = i;

            if (number == 0) {
                if (digit == 0) {
                    count++;
                }
                continue;
            }

            while (number > 0) {

                int currentDigit = number % 10;

                if (currentDigit == digit) {
                    count++;
                }

                number /= 10;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 25;
        int digit = 2;

        System.out.println("Number: " + n);
        System.out.println("Digit: " + digit);
        System.out.println("Occurrences: " +
                countDigitOccurrences(n, digit));
    }
}