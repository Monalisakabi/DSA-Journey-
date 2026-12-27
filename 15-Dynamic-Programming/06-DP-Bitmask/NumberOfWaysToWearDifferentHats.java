import java.util.*;

public class NumberOfWaysToWearDifferentHats {
    private static final int MOD = 1_000_000_007;

    public static int numberWays(List<List<Integer>> hats) {
        int n = hats.size();
        List<List<Integer>> peopleForHat = new ArrayList<>();

        for (int hat = 0; hat <= 40; hat++) {
            peopleForHat.add(new ArrayList<>());
        }

        for (int person = 0; person < n; person++) {
            for (int hat : hats.get(person)) {
                peopleForHat.get(hat).add(person);
            }
        }

        int states = 1 << n;
        int[] dp = new int[states];
        dp[0] = 1;

        for (int hat = 1; hat <= 40; hat++) {
            int[] next = dp.clone(); // Also count leaving this hat unused.

            for (int mask = 0; mask < states; mask++) {
                for (int person : peopleForHat.get(hat)) {
                    int bit = 1 << person;
                    if ((mask & bit) != 0) continue;

                    int newMask = mask | bit;
                    next[newMask] = (next[newMask] + dp[mask]) % MOD;
                }
            }
            dp = next;
        }

        return dp[states - 1];
    }

    public static void main(String[] args) {
        List<List<Integer>> hats = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(2, 3)
        );
        System.out.println(numberWays(hats));
    }
}