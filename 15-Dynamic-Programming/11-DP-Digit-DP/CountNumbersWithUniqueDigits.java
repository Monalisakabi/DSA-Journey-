public class CountNumbersWithUniqueDigits {

    public static int countNumbersWithUniqueDigits(int n) {

        if (n == 0) {
            return 1;
        }

        n = Math.min(n, 10);

        int count = 10;
        int uniqueNumbers = 9;
        int availableDigits = 9;

        for (int i = 2; i <= n; i++) {

            uniqueNumbers *= availableDigits;
            count += uniqueNumbers;
            availableDigits--;
        }

        return count;
    }

    public static void main(String[] args) {

        int n = 2;

        System.out.println(
            countNumbersWithUniqueDigits(n)
        );
    }
}