import java.util.*;

public class CheapestFlightsWithinKStops {

    public static int findCheapestPrice(
            int n, int[][] flights, int src, int dst, int k) {

        int[] distance = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE);

        distance[src] = 0;

        // At most K stops means at most K + 1 edges.
        for (int i = 0; i <= k; i++) {

            int[] temp = distance.clone();

            for (int[] flight : flights) {

                int from = flight[0];
                int to = flight[1];
                int price = flight[2];

                if (distance[from] != Integer.MAX_VALUE &&
                    distance[from] + price < temp[to]) {

                    temp[to] = distance[from] + price;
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

        int source = 0;
        int destination = 3;
        int k = 1;

        int result = findCheapestPrice(
                n, flights, source, destination, k);

        System.out.println("Cheapest flight price: " + result);
    }
}