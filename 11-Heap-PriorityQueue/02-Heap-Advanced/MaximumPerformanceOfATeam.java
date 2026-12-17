import java.util.*;

public class MaximumPerformanceOfATeam {

    static class Engineer {
        int speed;
        int efficiency;

        Engineer(int speed, int efficiency) {
            this.speed = speed;
            this.efficiency = efficiency;
        }
    }

    public static int maxPerformance(
            int n, int[] speed, int[] efficiency, int k) {

        final int MOD = 1_000_000_007;

        Engineer[] engineers = new Engineer[n];

        // Create engineer objects
        for (int i = 0; i < n; i++) {
            engineers[i] =
                new Engineer(speed[i], efficiency[i]);
        }

        // Sort engineers by efficiency in descending order
        Arrays.sort(engineers, (a, b) ->
            Integer.compare(b.efficiency, a.efficiency)
        );

        // Min Heap to maintain the k largest speeds
        PriorityQueue<Integer> minHeap =
            new PriorityQueue<>();

        long speedSum = 0;
        long maxPerformance = 0;

        for (Engineer engineer : engineers) {

            // Add current engineer's speed
            minHeap.offer(engineer.speed);
            speedSum += engineer.speed;

            // Keep at most k engineers
            if (minHeap.size() > k) {
                speedSum -= minHeap.poll();
            }

            // Current engineer has the minimum efficiency
            long performance =
                speedSum * engineer.efficiency;

            maxPerformance = Math.max(
                maxPerformance, performance
            );
        }

        return (int) (maxPerformance % MOD);
    }

    public static void main(String[] args) {

        int n = 6;

        int[] speed = {2, 10, 3, 1, 5, 8};
        int[] efficiency = {5, 4, 3, 9, 7, 2};

        int k = 2;

        int result = maxPerformance(
            n, speed, efficiency, k
        );

        System.out.println(
            "Maximum Team Performance: " + result
        );
    }
}