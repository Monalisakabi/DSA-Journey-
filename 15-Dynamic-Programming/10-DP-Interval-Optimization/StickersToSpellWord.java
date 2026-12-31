import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StickersToSpellWord {

    static Map<String, Integer> memo;

    public static int minStickers(String[] stickers, String target) {

        int[][] counts = new int[stickers.length][26];

        for (int i = 0; i < stickers.length; i++) {
            for (char ch : stickers[i].toCharArray()) {
                counts[i][ch - 'a']++;
            }
        }

        memo = new HashMap<>();
        memo.put("", 0);

        return solve(counts, target);
    }

    private static int solve(int[][] stickers, String target) {

        if (memo.containsKey(target)) {
            return memo.get(target);
        }

        int[] targetCount = new int[26];

        for (char ch : target.toCharArray()) {
            targetCount[ch - 'a']++;
        }

        int min = Integer.MAX_VALUE;

        for (int[] sticker : stickers) {

            // Skip stickers that do not contain the first target character.
            if (sticker[target.charAt(0) - 'a'] == 0) {
                continue;
            }

            StringBuilder remaining = new StringBuilder();

            for (int i = 0; i < 26; i++) {

                int left = targetCount[i] - sticker[i];

                for (int j = 0; j < left; j++) {
                    remaining.append((char) ('a' + i));
                }
            }

            int result = solve(stickers, remaining.toString());

            if (result != -1) {
                min = Math.min(min, result + 1);
            }
        }

        int answer = min == Integer.MAX_VALUE ? -1 : min;

        memo.put(target, answer);

        return answer;
    }

    public static void main(String[] args) {

        String[] stickers = {"with", "example", "science"};
        String target = "thehat";

        System.out.println(
                "Minimum Stickers Required: "
                + minStickers(stickers, target)
        );
    }
}