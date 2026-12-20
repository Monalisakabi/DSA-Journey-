import java.util.*;

public class DetectCycleInDirectedGraph {

    static boolean dfs(int node,
                       ArrayList<ArrayList<Integer>> graph,
                       boolean[] visited,
                       boolean[] pathVisited) {

        visited[node] = true;
        pathVisited[node] = true;

        for (int neighbour : graph.get(node)) {

            if (!visited[neighbour]) {

                if (dfs(neighbour, graph, visited, pathVisited)) {
                    return true;
                }

            } else if (pathVisited[neighbour]) {

                return true;
            }
        }

        pathVisited[node] = false;

        return false;
    }

    static boolean hasCycle(int vertices,
                            ArrayList<ArrayList<Integer>> graph) {

        boolean[] visited = new boolean[vertices];
        boolean[] pathVisited = new boolean[vertices];

        for (int i = 0; i < vertices; i++) {

            if (!visited[i]) {

                if (dfs(i, graph, visited, pathVisited)) {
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

        // Adding directed edges
        graph.get(0).add(1);
        graph.get(1).add(2);
        graph.get(2).add(3);
        graph.get(3).add(0);

        if (hasCycle(vertices, graph)) {
            System.out.println("Cycle Detected");
        } else {
            System.out.println("No Cycle Found");
        }
    }
}