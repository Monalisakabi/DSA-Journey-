import java.util.*;

public class StronglyConnectedComponentsKosaraju {

    static void dfs(int node, boolean[] visited,
                    ArrayList<ArrayList<Integer>> adj,
                    Stack<Integer> stack) {

        visited[node] = true;

        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adj, stack);
            }
        }

        stack.push(node);
    }

    static void reverseDfs(int node, boolean[] visited,
                           ArrayList<ArrayList<Integer>> reverseAdj) {

        visited[node] = true;

        System.out.print(node + " ");

        for (int neighbor : reverseAdj.get(node)) {
            if (!visited[neighbor]) {
                reverseDfs(neighbor, visited, reverseAdj);
            }
        }
    }

    static void kosaraju(int vertices,
                         ArrayList<ArrayList<Integer>> adj) {

        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Perform DFS and store finishing order
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, visited, adj, stack);
            }
        }

        // Step 2: Reverse all graph edges
        ArrayList<ArrayList<Integer>> reverseAdj =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            reverseAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < vertices; i++) {
            for (int neighbor : adj.get(i)) {
                reverseAdj.get(neighbor).add(i);
            }
        }

        // Step 3: DFS in reverse finishing order
        Arrays.fill(visited, false);

        int count = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();

            if (!visited[node]) {
                count++;

                System.out.print("SCC " + count + ": ");
                reverseDfs(node, visited, reverseAdj);
                System.out.println();
            }
        }

        System.out.println("Total SCCs: " + count);
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<ArrayList<Integer>> adj =
                new ArrayList<>();

        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(2);
        adj.get(2).add(1);
        adj.get(1).add(0);
        adj.get(0).add(3);
        adj.get(3).add(4);

        kosaraju(vertices, adj);
    }
}