import java.util.*;

public class StronglyConnectedComponentsTarjan {

    static int timer = 0;
    static int sccCount = 0;

    static void tarjanDFS(
            int node,
            ArrayList<ArrayList<Integer>> adj,
            int[] disc,
            int[] low,
            boolean[] inStack,
            Stack<Integer> stack) {

        disc[node] = low[node] = timer++;

        stack.push(node);
        inStack[node] = true;

        for (int neighbor : adj.get(node)) {

            if (disc[neighbor] == -1) {

                tarjanDFS(neighbor, adj, disc, low,
                          inStack, stack);

                low[node] = Math.min(low[node], low[neighbor]);

            } else if (inStack[neighbor]) {

                low[node] = Math.min(low[node], disc[neighbor]);
            }
        }

        if (low[node] == disc[node]) {

            sccCount++;

            System.out.print("SCC " + sccCount + ": ");

            int current;

            do {
                current = stack.pop();
                inStack[current] = false;

                System.out.print(current + " ");

            } while (current != node);

            System.out.println();
        }
    }

    static void findSCCs(
            int vertices,
            ArrayList<ArrayList<Integer>> adj) {

        int[] disc = new int[vertices];
        int[] low = new int[vertices];

        boolean[] inStack = new boolean[vertices];

        Stack<Integer> stack = new Stack<>();

        Arrays.fill(disc, -1);

        timer = 0;
        sccCount = 0;

        for (int i = 0; i < vertices; i++) {

            if (disc[i] == -1) {

                tarjanDFS(i, adj, disc, low,
                          inStack, stack);
            }
        }

        System.out.println("Total SCCs: " + sccCount);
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

        findSCCs(vertices, adj);
    }
}