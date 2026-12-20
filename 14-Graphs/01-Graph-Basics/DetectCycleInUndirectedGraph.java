import java.util.*;

public class DetectCycleInUndirectedGraph {

    static boolean dfs(int node, int parent,
                       ArrayList<ArrayList<Integer>> graph,
                       boolean[] visited) {

        visited[node] = true;

        for (int neighbour : graph.get(node)) {

            if (!visited[neighbour]) {

                if (dfs(neighbour, node, graph, visited)) {
                    return true;
                }

            } else if (neighbour != parent) {

                return true;
            }
        }

        return false;
    }

    static boolean hasCycle(int vertices,
                            ArrayList<ArrayList<Integer>> graph) {

        boolean[] visited = new boolean[vertices];

        // Check all connected components
        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                if (dfs(i, -1, graph, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int vertices = 4;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Adding undirected edges
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(3).add(2);
        graph.get(2).add(3);

        graph.get(2).add(0);
        graph.get(0).add(2);

        if (hasCycle(vertices, graph)) {
            System.out.println("Cycle Detected");
        } else {
            System.out.println("No Cycle Found");
        }
    }
}