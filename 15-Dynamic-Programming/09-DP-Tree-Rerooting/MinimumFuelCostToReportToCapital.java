import java.util.*;

public class MinimumFuelCostToReportToCapital {

    static List<List<Integer>> tree;
    static long fuelCost;
    static int seats;

    static int dfs(int node, int parent) {

        int people = 1;

        for (int child : tree.get(node)) {
            if (child == parent) {
                continue;
            }

            people += dfs(child, node);
        }

        if (node != 0) {
            fuelCost += (people + seats - 1) / seats;
        }

        return people;
    }

    public static long minimumFuelCost(int[][] roads, int seatCount) {

        int n = roads.length + 1;

        tree = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1];

            tree.get(u).add(v);
            tree.get(v).add(u);
        }

        seats = seatCount;
        fuelCost = 0;

        dfs(0, -1);

        return fuelCost;
    }

    public static void main(String[] args) {

        int[][] roads = {
            {0, 1},
            {0, 2},
            {0, 3}
        };

        int seats = 5;

        System.out.println(
            "Minimum Fuel Cost: " +
            minimumFuelCost(roads, seats)
        );
    }
}