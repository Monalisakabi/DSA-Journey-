import java.util.*;

public class NumbersAtMostNGivenDigitSet {

    public static int atMostNGivenDigitSet(String[] digits, int n) {

        String s = String.valueOf(n);
        int len = s.length();
        int count = 0;

        // Count numbers with fewer digits
        for (int i = 1; i < len; i++) {
            count += Math.pow(digits.length, i);
        }

        // Count numbers with the same number of digits
        for (int i = 0; i < len; i++) {

            boolean found = false;

            for (String digit : digits) {

                if (digit.charAt(0) < s.charAt(i)) {
                    count += Math.pow(digits.length, len - i - 1);
                } 
                else if (digit.charAt(0) == s.charAt(i)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                return count;
            }
        }

        return count + 1;
    }

    public static void main(String[] args) {

        String[] digits = {"1", "3", "5", "7"};
        int n = 100;

        System.out.println(atMostNGivenDigitSet(digits, n));
    }
}