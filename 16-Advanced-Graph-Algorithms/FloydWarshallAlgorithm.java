import java.util.*;

public class FloydWarshallAlgorithm {

    static final int INF = 99999;

    static void floydWarshall(int[][] graph, int vertices) {

        int[][] distance = new int[vertices][vertices];

        // Copy original graph
        for (int i = 0; i < vertices; i++) {
            distance[i] = graph[i].clone();
        }

        // Floyd-Warshall algorithm
        for (int k = 0; k < vertices; k++) {

            for (int i = 0; i < vertices; i++) {

                for (int j = 0; j < vertices; j++) {

                    if (distance[i][k] != INF &&
                        distance[k][j] != INF) {

                        distance[i][j] = Math.min(
                            distance[i][j],
                            distance[i][k] + distance[k][j]
                        );
                    }
                }
            }
        }

        // Check for negative weight cycle
        for (int i = 0; i < vertices; i++) {

            if (distance[i][i] < 0) {
                System.out.println(
                    "Graph contains a negative weight cycle."
                );
                return;
            }
        }

        // Print shortest distance matrix
        System.out.println("Shortest Distance Matrix:");

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (distance[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(distance[i][j] + " ");
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int vertices = 4;

        int[][] graph = {
            {0,   5,   INF, 10},
            {INF, 0,   3,   INF},
            {INF, INF, 0,   1},
            {INF, INF, INF, 0}
        };

        floydWarshall(graph, vertices);
    }
}