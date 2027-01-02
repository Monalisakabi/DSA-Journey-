import java.util.*;

public class BridgesInGraph {

    static int timer = 0;

    static void dfs(int node, int parent,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited,
                    int[] disc, int[] low) {

        visited[node] = true;

        disc[node] = low[node] = timer++;

        for (int neighbor : adj.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (!visited[neighbor]) {

                dfs(neighbor, node, adj, visited, disc, low);

                low[node] = Math.min(low[node], low[neighbor]);

                if (low[neighbor] > disc[node]) {
                    System.out.println(node + " - " + neighbor);
                }

            } else {

                low[node] = Math.min(low[node], disc[neighbor]);
            }
        }
    }

    static void findBridges(int vertices,
                            ArrayList<ArrayList<Integer>> adj) {

        boolean[] visited = new boolean[vertices];

        int[] disc = new int[vertices];
        int[] low = new int[vertices];

        timer = 0;

        System.out.println("Bridges in the graph:");

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {
                dfs(i, -1, adj, visited, disc, low);
            }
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

        findBridges(vertices, adj);
    }
}