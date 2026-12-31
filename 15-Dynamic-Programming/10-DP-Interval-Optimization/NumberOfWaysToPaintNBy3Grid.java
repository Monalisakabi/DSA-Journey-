public class NumberOfWaysToPaintNBy3Grid {

    private static final long MOD = 1_000_000_007;

    public static int numOfWays(int n) {

        long aba = 6;
        long abc = 6;

        for (int i = 2; i <= n; i++) {

            long newAba = (3 * aba + 2 * abc) % MOD;
            long newAbc = (2 * aba + 2 * abc) % MOD;

            aba = newAba;
            abc = newAbc;
        }

        return (int) ((aba + abc) % MOD);
    }

    public static void main(String[] args) {

        int n = 3;

        System.out.println(
                "Number of Ways: " + numOfWays(n)
        );
    }
}