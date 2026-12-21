import java.util.*;

public class ShortestPathInDAG {

    static class Edge {
        int destination;
        int weight;

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    public static void shortestPath(int vertices,
                                    List<List<Edge>> graph,
                                    int source) {

        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        // Perform topological sorting
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                topologicalSort(i, graph, visited, stack);
            }
        }

        int[] distance = new int[vertices];
        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[source] = 0;

        // Process vertices in topological order
        while (!stack.isEmpty()) {

            int node = stack.pop();

            if (distance[node] != Integer.MAX_VALUE) {

                for (Edge edge : graph.get(node)) {

                    int newDistance =
                            distance[node] + edge.weight;

                    if (newDistance < distance[edge.destination]) {
                        distance[edge.destination] = newDistance;
                    }
                }
            }
        }

        System.out.println("Shortest distances from source " + source + ":");

        for (int i = 0; i < vertices; i++) {

            if (distance[i] == Integer.MAX_VALUE) {
                System.out.println("To vertex " + i + " = Unreachable");
            } else {
                System.out.println("To vertex " + i + " = " + distance[i]);
            }
        }
    }

    private static void topologicalSort(int node,
                                        List<List<Edge>> graph,
                                        boolean[] visited,
                                        Stack<Integer> stack) {

        visited[node] = true;

        for (Edge edge : graph.get(node)) {

            if (!visited[edge.destination]) {
                topologicalSort(edge.destination, graph, visited, stack);
            }
        }

        stack.push(node);
    }

    public static void main(String[] args) {

        int vertices = 6;

        List<List<Edge>> graph = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(new Edge(1, 2));
        graph.get(0).add(new Edge(4, 1));

        graph.get(1).add(new Edge(2, 3));

        graph.get(2).add(new Edge(3, 6));

        graph.get(4).add(new Edge(2, 2));
        graph.get(4).add(new Edge(5, 4));

        graph.get(5).add(new Edge(3, 1));

        shortestPath(vertices, graph, 0);
    }
}