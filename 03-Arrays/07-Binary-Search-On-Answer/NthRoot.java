public class NthRoot {

    // Returns -1 if mid^n exceeds m, 1 if equals m, 0 if less than m
    public static int comparePower(int mid, int n, int m) {
        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= mid;

            if (result > m) {
                return -1;
            }
        }

        if (result == m) {
            return 1;
        }

        return 0;
    }

    public static int findNthRoot(int n, int m) {
        if (m < 0 || n <= 0) {
            return -1;
        }

        if (m == 0 || m == 1) {
            return m;
        }

        int low = 1;
        int high = m;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int comparison = comparePower(mid, n, m);

            if (comparison == 1) {
                return mid;
            } else if (comparison == 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int n = 3;
        int m = 27;

        System.out.println("Nth root: " + findNthRoot(n, m));
    }
}