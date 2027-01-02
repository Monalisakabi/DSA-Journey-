import java.util.*;

public class ArticulationPoints {

    static int timer = 0;

    static void dfs(int node, int parent,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited,
                    int[] disc, int[] low,
                    boolean[] isArticulation) {

        visited[node] = true;

        disc[node] = low[node] = timer++;

        int children = 0;

        for (int neighbor : adj.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (!visited[neighbor]) {

                children++;

                dfs(neighbor, node, adj, visited,
                    disc, low, isArticulation);

                low[node] = Math.min(low[node], low[neighbor]);

                if (parent != -1 && low[neighbor] >= disc[node]) {
                    isArticulation[node] = true;
                }

            } else {

                low[node] = Math.min(low[node], disc[neighbor]);
            }
        }

        if (parent == -1 && children > 1) {
            isArticulation[node] = true;
        }
    }

    static void findArticulationPoints(
            int vertices,
            ArrayList<ArrayList<Integer>> adj) {

        boolean[] visited = new boolean[vertices];
        boolean[] isArticulation = new boolean[vertices];

        int[] disc = new int[vertices];
        int[] low = new int[vertices];

        timer = 0;

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                dfs(i, -1, adj, visited,
                    disc, low, isArticulation);
            }
        }

        System.out.println("Articulation Points:");

        boolean found = false;

        for (int i = 0; i < vertices; i++) {

            if (isArticulation[i]) {
                System.out.print(i + " ");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No articulation points found.");
        } else {
            System.out.println();
        }
    }

    static void addEdge(ArrayList<ArrayList<Integer>> adj,
                        int u, int v) {

        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<ArrayList<Integer>> adj =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }

        addEdge(adj, 0, 1);
        addEdge(adj, 1, 2);
        addEdge(adj, 2, 0);
        addEdge(adj, 1, 3);
        addEdge(adj, 3, 4);

        findArticulationPoints(vertices, adj);
    }
}