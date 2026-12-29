import java.util.*;

public class MinimumTimeToCollectAllApples {

    static List<List<Integer>> graph;
    static List<Boolean> hasApple;

    private static int dfs(int node, int parent) {

        int time = 0;

        for (int child : graph.get(node)) {

            if (child == parent) {
                continue;
            }

            int childTime = dfs(child, node);

            if (childTime > 0 || hasApple.get(child)) {
                time += childTime + 2;
            }
        }

        return time;
    }

    public static int minTime(int n, int[][] edges,
                              List<Boolean> apples) {

        graph = new ArrayList<>();
        hasApple = apples;

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return dfs(0, -1);
    }

    public static void main(String[] args) {

        int n = 7;

        int[][] edges = {
            {0, 1},
            {0, 2},
            {1, 4},
            {1, 5},
            {2, 3},
            {2, 6}
        };

        List<Boolean> apples = Arrays.asList(
            false, false, true, false, true, true, false
        );

        System.out.println("Minimum Time to Collect Apples: "
                + minTime(n, edges, apples));
    }
}