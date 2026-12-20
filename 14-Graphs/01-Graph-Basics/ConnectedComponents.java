import java.util.*;

public class ConnectedComponents {

    static void dfs(int node,
                    ArrayList<ArrayList<Integer>> graph,
                    boolean[] visited) {

        visited[node] = true;

        for (int neighbour : graph.get(node)) {

            if (!visited[neighbour]) {
                dfs(neighbour, graph, visited);
            }
        }
    }

    static int countComponents(int vertices,
                               ArrayList<ArrayList<Integer>> graph) {

        boolean[] visited = new boolean[vertices];

        int components = 0;

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                components++;

                dfs(i, graph, visited);
            }
        }

        return components;
    }

    public static void main(String[] args) {

        int vertices = 6;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Component 1: 0, 1, 2
        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(0).add(2);
        graph.get(2).add(0);

        // Component 2: 3, 4
        graph.get(3).add(4);
        graph.get(4).add(3);

        // Component 3: 5 (isolated vertex)

        int result = countComponents(vertices, graph);

        System.out.println("Number of Connected Components: " + result);
    }
}