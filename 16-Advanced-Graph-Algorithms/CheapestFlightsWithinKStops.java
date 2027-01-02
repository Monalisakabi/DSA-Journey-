import java.util.*;

public class CheapestFlightsWithinKStops {

    static int findCheapestPrice(
            int n, int[][] flights,
            int src, int dst, int k) {

        int[] distance = new int[n];

        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[src] = 0;

        // At most k stops means at most k+1 edges
        for (int i = 0; i <= k; i++) {

            int[] temp = distance.clone();

            for (int[] flight : flights) {

                int u = flight[0];
                int v = flight[1];
                int price = flight[2];

                if (distance[u] != Integer.MAX_VALUE) {

                    temp[v] = Math.min(
                        temp[v],
                        distance[u] + price
                    );
                }
            }

            distance = temp;
        }

        return distance[dst] == Integer.MAX_VALUE
                ? -1 : distance[dst];
    }

    public static void main(String[] args) {

        int n = 4;

        int[][] flights = {
            {0, 1, 100},
            {1, 2, 100},
            {2, 0, 100},
            {1, 3, 600},
            {2, 3, 200}
        };

        int src = 0;
        int dst = 3;
        int k = 1;

        int result = findCheapestPrice(
            n, flights, src, dst, k
        );

        System.out.println("Cheapest Flight Price: " + result);
    }
}