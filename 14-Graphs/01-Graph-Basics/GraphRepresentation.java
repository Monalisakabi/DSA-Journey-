import java.util.*;

public class GraphRepresentation {

    public static void main(String[] args) {

        int vertices = 4;

        // Adjacency Matrix
        int[][] matrix = new int[vertices][vertices];

        // Adding edges
        addEdge(matrix, 0, 1);
        addEdge(matrix, 0, 2);
        addEdge(matrix, 1, 3);
        addEdge(matrix, 2, 3);

        System.out.println("Adjacency Matrix:");

        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // Adjacency List
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            list.add(new ArrayList<>());
        }

        addEdge(list, 0, 1);
        addEdge(list, 0, 2);
        addEdge(list, 1, 3);
        addEdge(list, 2, 3);

        System.out.println("\nAdjacency List:");

        for (int i = 0; i < vertices; i++) {
            System.out.println(i + " -> " + list.get(i));
        }
    }

    // Add edge in Adjacency Matrix
    static void addEdge(int[][] matrix, int u, int v) {
        matrix[u][v] = 1;
        matrix[v][u] = 1;
    }

    // Add edge in Adjacency List
    static void addEdge(ArrayList<ArrayList<Integer>> list, int u, int v) {
        list.get(u).add(v);
        list.get(v).add(u);
    }
}