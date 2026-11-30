public class SquareRoot {

    public static int findSquareRoot(int n) {
        int low = 0;
        int high = n;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Use long to avoid integer overflow
            if ((long) mid * mid <= n) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int n = 28;

        System.out.println("Integer square root: " + findSquareRoot(n));
    }
}