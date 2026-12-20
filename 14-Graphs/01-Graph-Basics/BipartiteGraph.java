import java.util.*;

public class BipartiteGraph {

    static boolean isBipartite(int vertices,
                               ArrayList<ArrayList<Integer>> graph) {

        int[] color = new int[vertices];

        Arrays.fill(color, -1);

        for (int i = 0; i < vertices; i++) {

            if (color[i] == -1) {

                Queue<Integer> queue = new LinkedList<>();

                queue.add(i);
                color[i] = 0;

                while (!queue.isEmpty()) {

                    int node = queue.poll();

                    for (int neighbour : graph.get(node)) {

                        if (color[neighbour] == -1) {

                            color[neighbour] = 1 - color[node];
                            queue.add(neighbour);

                        } else if (color[neighbour] == color[node]) {

                            return false;
                        }
                    }
                }
            }
        }

        return true;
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

        graph.get(0).add(2);
        graph.get(2).add(0);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(2).add(3);
        graph.get(3).add(2);

        boolean result = isBipartite(vertices, graph);

        System.out.println("Is Bipartite: " + result);
    }
}