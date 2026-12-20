import java.util.*;

public class TopologicalSort {

    static void topologicalSort(int vertices,
                                ArrayList<ArrayList<Integer>> graph) {

        int[] indegree = new int[vertices];

        // Calculate indegree of every vertex
        for (int i = 0; i < vertices; i++) {
            for (int neighbour : graph.get(i)) {
                indegree[neighbour]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();

        // Add vertices with indegree 0
        for (int i = 0; i < vertices; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        ArrayList<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();

            result.add(node);

            for (int neighbour : graph.get(node)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    queue.add(neighbour);
                }
            }
        }

        if (result.size() != vertices) {
            System.out.println("Topological Sort not possible (Cycle Detected)");
        } else {
            System.out.println("Topological Sort: " + result);
        }
    }

    public static void main(String[] args) {

        int vertices = 6;

        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Adding directed edges
        graph.get(5).add(2);
        graph.get(5).add(0);
        graph.get(4).add(0);
        graph.get(4).add(1);
        graph.get(2).add(3);
        graph.get(3).add(1);

        topologicalSort(vertices, graph);
    }
}