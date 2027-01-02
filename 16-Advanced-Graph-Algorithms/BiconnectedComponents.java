import java.util.*;

public class BiconnectedComponents {

    static int timer = 0;

    static void dfs(int node, int parent,
                    ArrayList<ArrayList<Integer>> adj,
                    boolean[] visited,
                    int[] disc, int[] low,
                    Stack<int[]> edgeStack) {

        visited[node] = true;

        disc[node] = low[node] = timer++;

        for (int neighbor : adj.get(node)) {

            if (neighbor == parent) {
                continue;
            }

            if (!visited[neighbor]) {

                edgeStack.push(new int[]{node, neighbor});

                dfs(neighbor, node, adj, visited,
                    disc, low, edgeStack);

                low[node] = Math.min(low[node], low[neighbor]);

                if (low[neighbor] >= disc[node]) {

                    System.out.print("BCC: ");

                    while (!edgeStack.isEmpty()) {

                        int[] edge = edgeStack.pop();

                        System.out.print(
                            "(" + edge[0] + "-" + edge[1] + ") "
                        );

                        if (edge[0] == node &&
                            edge[1] == neighbor) {
                            break;
                        }
                    }

                    System.out.println();
                }

            } else if (disc[neighbor] < disc[node]) {

                edgeStack.push(new int[]{node, neighbor});

                low[node] = Math.min(low[node], disc[neighbor]);
            }
        }
    }

    static void findBiconnectedComponents(
            int vertices,
            ArrayList<ArrayList<Integer>> adj) {

        boolean[] visited = new boolean[vertices];

        int[] disc = new int[vertices];
        int[] low = new int[vertices];

        Stack<int[]> edgeStack = new Stack<>();

        timer = 0;

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                dfs(i, -1, adj, visited,
                    disc, low, edgeStack);

                // Handle any remaining edges
                if (!edgeStack.isEmpty()) {

                    System.out.print("BCC: ");

                    while (!edgeStack.isEmpty()) {

                        int[] edge = edgeStack.pop();

                        System.out.print(
                            "(" + edge[0] + "-" + edge[1] + ") "
                        );
                    }

                    System.out.println();
                }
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

        findBiconnectedComponents(vertices, adj);
    }
}