public class CanIWin {
    public static boolean canIWin(int maxChoosableInteger, int desiredTotal) {
        if (desiredTotal <= 0) return true;

        int max = maxChoosableInteger;
        if (max * (max + 1) / 2 < desiredTotal) return false;

        byte[] memo = new byte[1 << max];
        return canWin(0, desiredTotal, max, memo);
    }

    private static boolean canWin(int mask, int remaining, int max, byte[] memo) {
        if (memo[mask] != 0) return memo[mask] == 1;

        for (int i = 1; i <= max; i++) {
            int bit = 1 << (i - 1);
            if ((mask & bit) != 0) continue;

            if (i >= remaining || !canWin(mask | bit, remaining - i, max, memo)) {
                memo[mask] = 1;
                return true;
            }
        }

        memo[mask] = -1;
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canIWin(10, 11));
        System.out.println(canIWin(10, 1));
    }
}