import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Collections;

public class MinimumRefuelingStops {

    public static int minRefuelStops(
            int target, int startFuel, int[][] stations) {

        // Sort stations by position
        Arrays.sort(stations, (a, b) ->
                Integer.compare(a[0], b[0]));

        // Max heap to select the station with maximum fuel
        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        long currentFuel = startFuel;
        int stops = 0;
        int i = 0;

        while (currentFuel < target) {

            // Add all reachable stations to the heap
            while (i < stations.length
                    && stations[i][0] <= currentFuel) {

                maxHeap.offer(stations[i][1]);
                i++;
            }

            // No reachable station is available
            if (maxHeap.isEmpty()) {
                return -1;
            }

            // Refuel using the station with maximum fuel
            currentFuel += maxHeap.poll();
            stops++;
        }

        return stops;
    }

    public static void main(String[] args) {

        int target = 100;
        int startFuel = 10;

        int[][] stations = {
            {10, 60},
            {20, 30},
            {30, 30},
            {60, 40}
        };

        System.out.println("Minimum Refueling Stops: "
                + minRefuelStops(target, startFuel, stations));
    }
}