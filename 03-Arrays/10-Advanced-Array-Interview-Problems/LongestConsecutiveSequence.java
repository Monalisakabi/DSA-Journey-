import java.util.HashSet;

public class LongestConsecutiveSequence {

    public static int longestConsecutive(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        // Insert all elements
        for (int num : arr) {
            set.add(num);
        }

        int maxLength = 0;

        // Find consecutive sequences
        for (int num : set) {

            // Check if num is the starting element
            if (!set.contains(num - 1)) {

                int currentNum = num;
                int count = 1;

                // Count consecutive elements
                while (set.contains(currentNum + 1)) {
                    currentNum++;
                    count++;
                }

                maxLength = Math.max(maxLength, count);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        int[] arr = {100, 4, 200, 1, 3, 2};

        System.out.println(
            "Longest Consecutive Sequence: "
            + longestConsecutive(arr)
        );
    }
}