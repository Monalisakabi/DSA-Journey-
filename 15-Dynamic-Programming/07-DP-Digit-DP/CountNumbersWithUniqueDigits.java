public class CountNumbersWithUniqueDigits {

    public static int countNumbersWithUniqueDigits(int n) {

        if (n == 0) {
            return 1;
        }

        int result = 10;
        int uniqueDigits = 9;
        int availableNumbers = 9;

        for (int i = 2; i <= n && i <= 10; i++) {
            uniqueDigits *= availableNumbers;
            result += uniqueDigits;
            availableNumbers--;
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 2;

        System.out.println("Input: " + n);
        System.out.println(
            "Count: " + countNumbersWithUniqueDigits(n)
        );
    }
}