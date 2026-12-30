import java.util.*;

public class MostProfitablePathInTree {

    static List<List<Integer>> tree;
    static int[] bobTime;
    static int answer;

    static void findBobPath(int node, int parent, int time, int bob) {

        bobTime[node] = time;

        if (node == bob) {
            return;
        }

        for (int child : tree.get(node)) {
            if (child != parent) {
                findBobPath(child, node, time + 1, bob);

                if (bobTime[bob] != Integer.MAX_VALUE) {
                    return;
                }
            }
        }

        bobTime[node] = Integer.MAX_VALUE;
    }

    static void findAlicePath(int node, int parent,
                              int time, int income,
                              int[] amount) {

        if (time < bobTime[node]) {
            income += amount[node];
        } else if (time == bobTime[node]) {
            income += amount[node] / 2;
        }

        boolean isLeaf = true;

        for (int child : tree.get(node)) {
            if (child != parent) {
                isLeaf = false;
                findAlicePath(child, node, time + 1,
                              income, amount);
            }
        }

        if (isLeaf) {
            answer = Math.max(answer, income);
        }
    }

    public static int mostProfitablePath(
            int[][] edges, int bob, int[] amount) {

        int n = amount.length;

        tree = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            tree.get(edge[0]).add(edge[1]);
            tree.get(edge[1]).add(edge[0]);
        }

        bobTime = new int[n];
        Arrays.fill(bobTime, Integer.MAX_VALUE);

        findBobPath(0, -1, 0, bob);

        answer = Integer.MIN_VALUE;

        findAlicePath(0, -1, 0, 0, amount);

        return answer;
    }

    public static void main(String[] args) {

        int[][] edges = {
            {0, 1},
            {1, 2},
            {1, 3},
            {3, 4}
        };

        int bob = 3;

        int[] amount = {
            -2, 4, 2, -4, 6
        };

        System.out.println(
            "Maximum Profit: " +
            mostProfitablePath(edges, bob, amount)
        );
    }
}