import java.util.*;

public class ShortestSuperstring {
    public static String shortestSuperstring(String[] words) {
        List<String> filtered = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            boolean contained = false;
            for (int j = 0; j < words.length; j++) {
                if (i != j && words[j].contains(words[i]) &&
                    (words[j].length() > words[i].length() || j < i)) {
                    contained = true;
                    break;
                }
            }
            if (!contained) filtered.add(words[i]);
        }

        int n = filtered.size();
        if (n == 0) return "";

        int[][] overlap = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                String a = filtered.get(i);
                String b = filtered.get(j);
                for (int len = Math.min(a.length(), b.length()); len > 0; len--) {
                    if (a.endsWith(b.substring(0, len))) {
                        overlap[i][j] = len;
                        break;
                    }
                }
            }
        }

        int states = 1 << n;
        int[][] dp = new int[states][n];
        int[][] parent = new int[states][n];
        for (int mask = 0; mask < states; mask++) {
            Arrays.fill(dp[mask], Integer.MAX_VALUE);
            Arrays.fill(parent[mask], -1);
        }

        for (int i = 0; i < n; i++) {
            dp[1 << i][i] = filtered.get(i).length();
        }

        for (int mask = 1; mask < states; mask++) {
            for (int last = 0; last < n; last++) {
                if (dp[mask][last] == Integer.MAX_VALUE) continue;
                for (int next = 0; next < n; next++) {
                    if ((mask & (1 << next)) != 0) continue;
                    int newMask = mask | (1 << next);
                    int length = dp[mask][last] + filtered.get(next).length()
                                 - overlap[last][next];
                    if (length < dp[newMask][next]) {
                        dp[newMask][next] = length;
                        parent[newMask][next] = last;
                    }
                }
            }
        }

        int mask = states - 1;
        int last = 0;
        for (int i = 1; i < n; i++) {
            if (dp[mask][i] < dp[mask][last]) last = i;
        }

        List<Integer> order = new ArrayList<>();
        while (last != -1) {
            order.add(last);
            int previous = parent[mask][last];
            mask ^= 1 << last;
            last = previous;
        }
        Collections.reverse(order);

        StringBuilder result = new StringBuilder(filtered.get(order.get(0)));
        for (int i = 1; i < order.size(); i++) {
            int a = order.get(i - 1);
            int b = order.get(i);
            result.append(filtered.get(b).substring(overlap[a][b]));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String[] words = {"alex", "loves", "leetcode"};
        System.out.println(shortestSuperstring(words));
    }
}