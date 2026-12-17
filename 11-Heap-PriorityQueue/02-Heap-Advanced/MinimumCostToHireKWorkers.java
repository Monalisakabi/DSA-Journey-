import java.util.*;

public class MinimumCostToHireKWorkers {

    static class Worker {
        int quality;
        int wage;
        double ratio;

        Worker(int quality, int wage) {
            this.quality = quality;
            this.wage = wage;
            this.ratio = (double) wage / quality;
        }
    }

    public static double mincostToHireWorkers(
            int[] quality, int[] wage, int k) {

        int n = quality.length;

        Worker[] workers = new Worker[n];

        // Create worker objects
        for (int i = 0; i < n; i++) {
            workers[i] = new Worker(quality[i], wage[i]);
        }

        // Sort workers by wage-to-quality ratio
        Arrays.sort(workers,
            Comparator.comparingDouble(worker -> worker.ratio));

        // Max Heap to maintain k smallest qualities
        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        int totalQuality = 0;
        double minimumCost = Double.MAX_VALUE;

        for (Worker worker : workers) {

            maxHeap.offer(worker.quality);
            totalQuality += worker.quality;

            // Keep only k workers
            if (maxHeap.size() > k) {
                totalQuality -= maxHeap.poll();
            }

            // Calculate cost when exactly k workers are selected
            if (maxHeap.size() == k) {

                double currentCost =
                    totalQuality * worker.ratio;

                minimumCost = Math.min(
                    minimumCost, currentCost
                );
            }
        }

        return minimumCost;
    }

    public static void main(String[] args) {

        int[] quality = {10, 20, 5};
        int[] wage = {70, 50, 30};

        int k = 2;

        double result = mincostToHireWorkers(
            quality, wage, k
        );

        System.out.println(
            "Minimum Hiring Cost: " + result
        );
    }
}