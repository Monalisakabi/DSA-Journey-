import java.util.*;

public class CountNumberOfPossibleRootNodes {

    static List<List<Integer>> tree;
    static Set<Long> guesses;
    static int correctGuesses;
    static int answer;
    static int k;

    static long encode(int u, int v) {
        return ((long) u << 32) | (v & 0xffffffffL);
    }

    // Count correct guesses when node 0 is the root.
    static void dfsCount(int node, int parent) {

        for (int child : tree.get(node)) {

            if (child == parent) {
                continue;
            }

            if (guesses.contains(encode(node, child))) {
                correctGuesses++;
            }

            dfsCount(child, node);
        }
    }

    // Recalculate correct guesses when changing the root.
    static void reroot(int node, int parent, int count) {

        if (count >= k) {
            answer++;
        }

        for (int child : tree.get(node)) {

            if (child == parent) {
                continue;
            }

            int newCount = count;

            if (guesses.contains(encode(node, child))) {
                newCount--;
            }

            if (guesses.contains(encode(child, node))) {
                newCount++;
            }

            reroot(child, node, newCount);
        }
    }

    public static int rootCount(
            int[][] edges, int[][] guessPairs, int threshold) {

        int n = edges.length + 1;

        tree = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            tree.get(edge[0]).add(edge[1]);
            tree.get(edge[1]).add(edge[0]);
        }

        guesses = new HashSet<>();

        for (int[] guess : guessPairs) {
            guesses.add(encode(guess[0], guess[1]));
        }

        k = threshold;
        correctGuesses = 0;
        answer = 0;

        dfsCount(0, -1);

        reroot(0, -1, correctGuesses);

        return answer;
    }

    public static void main(String[] args) {

        int[][] edges = {
            {0, 1},
            {1, 2},
            {1, 3}
        };

        int[][] guesses = {
            {0, 1},
            {1, 2},
            {1, 3}
        };

        int k = 2;

        System.out.println(
            "Possible Root Nodes: " +
            rootCount(edges, guesses, k)
        );
    }
}