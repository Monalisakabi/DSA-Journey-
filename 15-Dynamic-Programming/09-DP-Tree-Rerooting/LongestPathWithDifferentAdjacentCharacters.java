import java.util.*;

public class LongestPathWithDifferentAdjacentCharacters {

    static List<List<Integer>> tree;
    static String labels;
    static int longestPath;

    static int dfs(int node) {

        int longest = 0;
        int secondLongest = 0;

        for (int child : tree.get(node)) {

            int childLength = dfs(child);

            if (labels.charAt(node) != labels.charAt(child)) {

                if (childLength > longest) {
                    secondLongest = longest;
                    longest = childLength;
                } else if (childLength > secondLongest) {
                    secondLongest = childLength;
                }
            }
        }

        longestPath = Math.max(
            longestPath,
            longest + secondLongest + 1
        );

        return longest + 1;
    }

    public static int longestPath(int[] parent, String s) {

        int n = parent.length;

        tree = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 1; i < n; i++) {
            tree.get(parent[i]).add(i);
        }

        labels = s;
        longestPath = 1;

        dfs(0);

        return longestPath;
    }

    public static void main(String[] args) {

        int[] parent = {
            -1, 0, 0, 1, 1, 2
        };

        String s = "abacbe";

        System.out.println(
            "Longest Path Length: " +
            longestPath(parent, s)
        );
    }
}