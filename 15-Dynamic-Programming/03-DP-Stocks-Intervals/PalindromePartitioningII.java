public class PalindromePartitioningII {
    public static int minCut(String s) {
        int n = s.length();
        if (n == 0) {
            return 0;
        }

        boolean[][] palindrome = new boolean[n][n];
        int[] cuts = new int[n];

        for (int end = 0; end < n; end++) {
            cuts[end] = end;

            for (int start = 0; start <= end; start++) {
                if (s.charAt(start) == s.charAt(end)
                        && (end - start < 2
                        || palindrome[start + 1][end - 1])) {
                    palindrome[start][end] = true;
                    int needed = start == 0 ? 0 : cuts[start - 1] + 1;
                    cuts[end] = Math.min(cuts[end], needed);
                }
            }
        }

        return cuts[n - 1];
    }

    public static void main(String[] args) {
        System.out.println("Minimum Cuts: " + minCut("aab"));
    }
}